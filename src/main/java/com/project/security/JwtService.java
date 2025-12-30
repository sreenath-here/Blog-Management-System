package com.project.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtService {

  // load from application properties or environment
  @Value("${security.jwt.secret}")
  private String secret; // Base64-encoded 256-bit secret recommended

  @Value("${security.jwt.access-token-minutes:15}")
  private long accessMinutes;

  @Value("${security.jwt.refresh-token-days:7}")
  private long refreshDays;

  private Key hmacKey() {
    // if secret is plain text, use Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8))
    return io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  public String generateAccessToken(String username, Collection<String> roles) {
    Instant now = Instant.now();
    return io.jsonwebtoken.Jwts.builder()
        .setSubject(username)
        .claim("roles", roles)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(now.plus(Duration.ofMinutes(accessMinutes))))
        .signWith(hmacKey(), io.jsonwebtoken.SignatureAlgorithm.HS256)
        .compact();
  }

  public String generateRefreshToken(String username) {
    Instant now = Instant.now();
    return io.jsonwebtoken.Jwts.builder()
        .setSubject(username)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(now.plus(Duration.ofDays(refreshDays))))
        .signWith(hmacKey(), io.jsonwebtoken.SignatureAlgorithm.HS256)
        .compact();
  }

  public String extractUsername(String token) {
    return io.jsonwebtoken.Jwts.parserBuilder()
        .setSigningKey(hmacKey())
        .build()
        .parseClaimsJws(token)
        .getBody()
        .getSubject();
  }

  public boolean isTokenValid(String token) {
    try {
      io.jsonwebtoken.Jwts.parserBuilder()
          .setSigningKey(hmacKey())
          .build()
          .parseClaimsJws(token); // throws if invalid/expired
      return true;
    } catch (io.jsonwebtoken.JwtException e) {
      return false;
    }
  }
}


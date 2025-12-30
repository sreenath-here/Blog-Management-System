package com.project.controllers;

import com.project.dto.AuthRequest;
import com.project.dto.AuthResponse;
import com.project.dto.RefreshRequest;
import com.project.dto.UserDTO;
import com.project.model.User;
import com.project.repository.UserRepository;
import com.project.security.JwtService;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public AuthController(AuthenticationConfiguration authConfig,
                          UserDetailsService uds,
                          JwtService jwtService,
                          PasswordEncoder encoder,
                          UserRepository repo) throws Exception {
        this.authenticationManager = authConfig.getAuthenticationManager();
        this.userDetailsService = uds;
        this.jwtService = jwtService;
        this.passwordEncoder = encoder;
        this.userRepository = repo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserDTO dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        User u = new User();
        u.setUsername(dto.getUsername());
        u.setPassword(passwordEncoder.encode(dto.getPassword())); // BCrypt
        // Set details (email, bio) if you want, and link both sides if using OneToOne
        userRepository.save(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    }

    @PostMapping("/login") 
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest req) {
        // authenticate credentials (throws if invalid)
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.username(), req.password())
        );

        var userDetails = userDetailsService.loadUserByUsername(req.username());
        var roles = userDetails.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority).collect(Collectors.toList());

        String access = jwtService.generateAccessToken(req.username(), roles);
        String refresh = jwtService.generateRefreshToken(req.username());
        return ResponseEntity.ok(new AuthResponse(access, refresh));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshRequest req) {
        if (!jwtService.isTokenValid(req.refreshToken())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String username = jwtService.extractUsername(req.refreshToken());
        var userDetails = userDetailsService.loadUserByUsername(username);
        var roles = userDetails.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority).collect(Collectors.toList());

        String access = jwtService.generateAccessToken(username, roles);
        // Optionally rotate refresh tokens here (recommended in production)
        return ResponseEntity.ok(new AuthResponse(access, req.refreshToken()));
    }
}


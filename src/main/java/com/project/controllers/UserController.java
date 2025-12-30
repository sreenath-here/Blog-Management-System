package com.project.controllers;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.UserDTO;
import com.project.model.User;
import com.project.service.UserService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
	
	@Autowired
	public UserService userService;
	
	@GetMapping("/me")
	public ResponseEntity<User> getCurrentUser(Authentication authentication) {
	    // Spring Security automatically provides the 'authentication' object from the JWT
	    String username = authentication.getName();
	    User user = userService.findByUsername(username); 
	    return ResponseEntity.ok(user);
	}
	
	@PostMapping
	public ResponseEntity<User> createUser(@Valid @RequestBody UserDTO user){
		return ResponseEntity.status(201).body(userService.createUser(user));
	}
	@GetMapping
	public ResponseEntity<List<User>>  getAllUsers(){
		return ResponseEntity.status(200).body(userService. getAllUsers());
	}
	@GetMapping("/{id}")
	public ResponseEntity<User>  getUsersById(@PathVariable Long id){
		return ResponseEntity.status(200).body(userService. getUsersById(id));
	}
	@PutMapping("/{id}")
	public ResponseEntity<User>  updateUser(@PathVariable Long id,@Valid @RequestBody UserDTO user){
		return ResponseEntity.status(200).body(userService.updateUser(id,user));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void>  deleteById(@PathVariable Long id){
		userService.deleteById(id);
		return ResponseEntity.status(204).build();
	}

}

package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.dto.UserDTO;
import com.project.exceptions.ResourceNotFoundException;
import com.project.model.User;
import com.project.model.UserDetails;
import com.project.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	@Autowired
	public UserRepository userRepository;
	
	@Autowired
	public PasswordEncoder passwordEncoder;

	public User createUser(UserDTO user) {
		User u = new User();
		u.setUsername(user.getUsername());
		

		// inject PasswordEncoder
		u.setPassword(passwordEncoder.encode(user.getPassword()));


		// details
		UserDetails details = new UserDetails();
		details.setEmail(user.getEmail());
		details.setBio(user.getBio());
		
		System.out.println(details.getBio() + details.getEmail());

		u.setDetails(details);
		details.setUser(u);

		// save
		return userRepository.save(u);

	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public User getUsersById(Long id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
	}

	public User updateUser(Long id, UserDTO dto) {

		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

		// update simple fields
		if (dto.getUsername() != null)
			user.setUsername(dto.getUsername());
		if (dto.getPassword() != null)
			// inject PasswordEncoder
			user.setPassword(passwordEncoder.encode(dto.getPassword()));

		// update details (create if missing)
		UserDetails details = user.getDetails();
		if (details == null) {
			details = new UserDetails();
			user.setDetails(details);
			details.setUser(user);
		}
		if (dto.getEmail() != null)
			details.setEmail(dto.getEmail());
		if (dto.getBio() != null)
			details.setBio(dto.getBio());

		return userRepository.save(user);

	}

	public void deleteById(Long id) {
		userRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
		userRepository.deleteById(id);
	}

	@Transactional
	public User findByUsername(String username) { 
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
	}

}

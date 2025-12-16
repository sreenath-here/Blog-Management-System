package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.UserDTO;
import com.project.model.User;
import com.project.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	public UserRepository userRepository;
	
	
	public User createUser(UserDTO user) {
		User u=new User();
		u.setUsername(user.getUsername());
		u.setEmail(user.getEmail());
		return userRepository.save(u);
		
	}
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	public User getUsersById(Long id) {
		return userRepository.findById(id).orElse(null);
	}
	public User updateUser(Long id,UserDTO user) {
		User u=new User();
		u.setUsername(user.getUsername());
		u.setEmail(user.getEmail());
		return userRepository.save(u);
	}
	public void deleteById(Long id) {
		userRepository.deleteById(id);
	}
	

}

package com.project.dto;

import com.project.validations.Password;
import com.project.validations.UserName;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserDTO {
	
	@Email(message = "Please enter proper Email Id")
	private String email;
	
//	Between 5 and 20 characters long.
//	Allowed characters: alphanumeric (a-zA-Z0-9), underscore (_), hyphen (-), and dot (.).
//	Must start and end with an alphanumeric character.
//	Cannot have consecutive special characters (e.g., user..name). 
	@UserName
	private String username;
	
	
//	(?=.*[a-z]) → at least one lowercase
//	(?=.*[A-Z]) → at least one uppercase
//	(?=.*\\d)   → at least one digit
//	(?=.*[@$!%*?&]) → at least one special char from the set @$!%*?&
//	(?=\\S+$)   → no whitespace anywhere
//	[A-Za-z\\d@$!%*?&]{8,20} → total length between 8 and 20, only allowed characters
	@Password
	private String password;
	
	@NotBlank(message = "Bio should not be empty")
	private String bio;

	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getBio() {
		return bio;
	}
	public void setBio(String bio) {
		this.bio = bio;
	}
}

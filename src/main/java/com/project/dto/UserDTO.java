package com.project.dto;

import java.util.List;

public class UserDTO {
	
	private Long id;
	private String email;
	private String username;
	//private List<PostDTO> posts;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
//	public List<PostDTO> getPosts() {
//		return posts;
//	}
	
	
}

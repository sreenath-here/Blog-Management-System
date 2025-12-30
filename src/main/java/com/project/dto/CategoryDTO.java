package com.project.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryDTO {
	
	@NotBlank(message = "Category Name cannot be empty")
	private String name;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	
}

package com.project.controllers;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.CategoryDTO;
import com.project.model.Category;
import com.project.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/category")
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {
	@Autowired
	public CategoryService categoryService;
	
	@PostMapping
	public ResponseEntity<Category> create(@Valid @RequestBody CategoryDTO category){
		return ResponseEntity.status(201).body(categoryService.create(category));
	}
	@GetMapping
	public ResponseEntity<List<Category>> getAllCategory(){
		return ResponseEntity.status(200).body(categoryService.getAllCategory());
	}
	@GetMapping("/{id}")
	public ResponseEntity<Category> getCategoryById(@PathVariable Long id){
		return ResponseEntity.status(200).body(categoryService.getCategoryById(id));
	}
	@PutMapping
	public ResponseEntity<Category> updateCategory(@PathVariable Long id,@Valid @RequestBody CategoryDTO category){
		return ResponseEntity.status(200).body(categoryService.updateCategory(id,category));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
		categoryService.deleteCategory(id);
		return ResponseEntity.status(204).build();
	}

}

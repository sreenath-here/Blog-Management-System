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

import com.project.dto.PostDTO;
import com.project.model.Post;
import com.project.service.PostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/posts")
@CrossOrigin(origins = "http://localhost:3000")
public class PostController {
	
	@Autowired
	public PostService postService;
	
	@PostMapping
	public ResponseEntity<Post> createPost(@Valid @RequestBody PostDTO post){
		return ResponseEntity.status(201).body(postService.createPost(post));
	}
	
	@GetMapping
	public ResponseEntity<List<Post>> getAllPost(){
		return ResponseEntity.status(200).body(postService.getAllPost());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Post> getPostById(@PathVariable Long id){
		return ResponseEntity.status(200).body(postService.getPostById(id));
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Post>> getPostsByUserId(@PathVariable Long userId) {
	    List<Post> posts = postService.getPostsByUserId(userId);
	    return ResponseEntity.ok(posts);
	}
	
	@PutMapping
	public ResponseEntity<Post> UpdatePost(@PathVariable Long id,@Valid @RequestBody PostDTO post){
		return ResponseEntity.status(200).body(postService.UpdatePost(id, post));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletePost(@PathVariable Long id){
		postService.deletePost(id);
		return ResponseEntity.status(204).build();
	}

}

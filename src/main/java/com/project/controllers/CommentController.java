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

import com.project.dto.CommentDTO;
import com.project.dto.GetCommentDTO;
import com.project.model.Comment;
import com.project.service.CommentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/comments")
@CrossOrigin(origins = "http://localhost:3000")
public class CommentController {
	
	@Autowired
	public CommentService commentService;
	@PostMapping
	public ResponseEntity<Comment> createComment(@Valid @RequestBody CommentDTO comment){
		return ResponseEntity.status(201).body(commentService.createComment(comment));
	}
	@GetMapping
	public ResponseEntity<List<Comment>> getAllComment(){
		return ResponseEntity.status(200).body(commentService.getAllComment());
	}
	@GetMapping("/{id}")
	public ResponseEntity<GetCommentDTO> getCommentById(@PathVariable Long id){
		return ResponseEntity.status(200).body(commentService.getCommentById(id));
	}
	@PutMapping
	public ResponseEntity<Comment> updateComment(@PathVariable Long id,@Valid @RequestBody CommentDTO comment){
		return ResponseEntity.status(200).body(commentService.updateComment(id,comment));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteComment(@PathVariable Long id){
		commentService.deleteComment(id);
		return ResponseEntity.status(204).build();
	}
}

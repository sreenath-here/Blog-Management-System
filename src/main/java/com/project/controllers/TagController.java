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

import com.project.dto.TagDTO;
import com.project.model.Tag;
import com.project.service.TagService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tags")
@CrossOrigin(origins = "http://localhost:3000")
public class TagController {
	
	@Autowired
	public TagService tagService;
	
	@PostMapping
	public ResponseEntity<Tag> createTag(@Valid @RequestBody TagDTO tags){
		return ResponseEntity.status(201).body(tagService.createTag(tags));
	}
	@GetMapping
	public ResponseEntity<List<Tag>> getAllTags(){
		return ResponseEntity.status(200).body(tagService.getAllTags());
	}
	@GetMapping("/{id}")
	public ResponseEntity<Tag> getTagById(@PathVariable Long id){
		return ResponseEntity.status(200).body(tagService.getTagById(id));
	}
	@PutMapping
	public ResponseEntity<Tag> updateTag(@PathVariable Long id,@Valid @RequestBody TagDTO tags){
		return ResponseEntity.status(200).body(tagService.updateTag(id, tags));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTag(@RequestBody Long id){
		tagService.deleteTag(id);
		return ResponseEntity.status(204).build();
		
	}

}

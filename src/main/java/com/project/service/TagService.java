package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.TagDTO;
import com.project.model.Tag;
import com.project.repository.TagRepository;

@Service
public class TagService {
	
	@Autowired
	public TagRepository tagRepository;
	
	public Tag createTag(TagDTO tags) {
		Tag t=new Tag();
		t.setName(tags.getName());
		return tagRepository.save(t);
	}
	
	public List<Tag> getAllTags(){
		return tagRepository.findAll();
	}
	
	public Tag getTagById(Long id) {
		return tagRepository.findById(id).orElse(null);
	}
	
	public Tag updateTag(Long id,TagDTO tags) {
		Tag t=new Tag();
		t.setName(tags.getName());
		return tagRepository.save(t);
	}
	public void deleteTag(Long id) {
		tagRepository.deleteById(id);
	}

}

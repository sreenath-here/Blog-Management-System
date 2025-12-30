package com.project.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.PostDTO;
import com.project.exceptions.ResourceNotFoundException;
import com.project.model.Category;
import com.project.model.Post;
import com.project.model.Tag;
import com.project.model.User;
import com.project.repository.CategoryRepository;
import com.project.repository.PostRepository;
import com.project.repository.TagRepository;
import com.project.repository.UserRepository;

@Service
public class PostService {

	@Autowired
	public PostRepository postRepository;

	@Autowired
	public UserRepository userRepository;

	@Autowired
	public CategoryRepository categoryRepository;

	@Autowired
	public TagRepository tagRepository;

	public Post createPost(PostDTO post) {
		Post p = new Post();

		p.setTitle(post.getTitle());

		// user
		User user = userRepository.findById(post.getUserId())
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID:" + post.getUserId()));
		p.setUser(user);

		// tags
		Set<Tag> tags = toTags(post.getTags());
		p.setTags(tags);

		// Find Category
		Category category = categoryRepository.findById(post.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + post.getCategoryId()));
		p.setCategory(category);
		p.setContent(post.getContent());
		return postRepository.save(p);

	}

	public List<Post> getAllPost() {
		return postRepository.findAll();

	}

	public Post getPostById(Long id) {
		return postRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));

	}

	public Post UpdatePost(Long id, PostDTO post) {
		Post p = new Post();

		p.setTitle(post.getTitle());
		// user
		User user = userRepository.findById(post.getUserId())
				.orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
		p.setUser(user);

		// tags
		Set<Tag> tags = toTags(post.getTags());
		p.setTags(tags);

		// Find Category
		Category category = categoryRepository.findById(post.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + post.getCategoryId()));
		p.setCategory(category);
		p.setContent(post.getContent());
		return postRepository.save(p);
	}

	public void deletePost(Long id) {

		if (!postRepository.existsById(id)) {
			throw new ResourceNotFoundException("Post not found with id: " + id);
		}
		postRepository.deleteById(id);

	}

	/**
	 * Map incoming tag names to Tag entities, creating them if they don't exist.
	 */
	private Set<Tag> toTags(List<String> tagNames) {
		Set<Tag> result = new HashSet<>();
		if (tagNames == null)
			return result;

		for (String raw : tagNames) {
			if (raw == null)
				continue;
			String name = raw.trim();
			if (name.isEmpty())
				continue;

			// case-insensitive lookup; normalize to lower-case if you prefer unique casing
			Tag tag = tagRepository.findByNameIgnoreCase(name).orElse(new Tag(name));
			Tag savedtag = tagRepository.save(tag);
			result.add(savedtag);
		}
		return result;
	}

	public List<Post> getPostsByUserId(Long userId) {
		
		return postRepository.findByUserId(userId);
	}

}

package com.project.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.PostDTO;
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
		User user = userRepository.findById(post.getUserId()).orElse(null);
		p.setUser(user);

		// tags
		Set<Tag> tags = tagRepository.findAllById(post.getTagsId()).stream().collect(Collectors.toSet());
		p.setTags(tags);

		// Find Category
		Category category = categoryRepository.findById(post.getCategoryId()).orElse(null);
		p.setCategory(category);
		p.setContent(post.getContent());
		return postRepository.save(p);

	}

	public List<Post> getAllPost() {
		return postRepository.findAll();

	}

	public PostDTO getPostById(Long id) {
		PostDTO p = new PostDTO();

		Post post = postRepository.findById(id).orElse(null);

		p.setPostId(post.getId());
		p.setContent(post.getContent());
		p.setTitle(post.getTitle());
		p.setUserId(post.getUser().getId());

		return p;
	}

	public Post UpdatePost(Long id, PostDTO post) {
		Post p = new Post();

		p.setTitle(post.getTitle());
		// user
		User user = userRepository.findById(post.getUserId()).orElse(null);
		p.setUser(user);

		// tags
		Set<Tag> tags = tagRepository.findAllById(post.getTagsId()).stream().collect(Collectors.toSet());
		p.setTags(tags);

		// Find Category
		Category category = categoryRepository.findById(post.getCategoryId()).orElse(null);
		p.setCategory(category);
		p.setContent(post.getContent());
		return postRepository.save(p);
	}

	public void deletePost(Long id) {
		postRepository.deleteById(id);
	}

}

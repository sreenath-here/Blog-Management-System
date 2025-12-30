package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.CommentDTO;
import com.project.dto.GetCommentDTO;
import com.project.model.Comment;
import com.project.model.Post;
import com.project.model.User;
import com.project.repository.CommentRepository;
import com.project.repository.PostRepository;
import com.project.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class CommentService {

	@Autowired
	public CommentRepository commentRepository;

	@Autowired
	public UserRepository userRepository;

	@Autowired
	public PostRepository postRepository;

	public Comment createComment(CommentDTO comment) {
		Comment comm = new Comment();

		comm.setContent(comment.getContent());

		// find Post
		Post post = postRepository.findById(comment.getPostId()).orElse(null);
		comm.setPost(post);

		User user = userRepository.findById(comment.getUserId()).orElse(null);
		comm.setUser(user);

		return commentRepository.save(comm);
	}

	@Transactional
	public List<Comment> getAllComment() {
		return commentRepository.findAll();
	}

	public GetCommentDTO getCommentById(Long id) {
		GetCommentDTO dto = new GetCommentDTO();
		Comment c = commentRepository.findById(id).orElse(null);
		
		dto.setContent(c.getContent());
		
		//userName
		User u = userRepository.findById(c.getUser().getId()).orElse(null);
		dto.setUsername(u.getUsername());
		
		return dto;
	}

	public Comment updateComment(Long id, CommentDTO comment) {
		Comment comm = new Comment();

		comm.setContent(comment.getContent());
		// find Post
		Post post = postRepository.findById(comment.getPostId()).orElse(null);
		comm.setPost(post);

		User user = userRepository.findById(comment.getUserId()).orElse(null);
		comm.setUser(user);

		return commentRepository.save(comm);
	}

	public void deleteComment(Long id) {
		commentRepository.deleteById(id);
	}

}

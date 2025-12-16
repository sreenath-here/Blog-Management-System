package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.CommentDTO;
import com.project.model.Comment;
import com.project.repository.CommentRepository;

@Service
public class CommentService {
	
	@Autowired
	public CommentRepository commentRepository;
	
	public Comment createComment(CommentDTO comment) {
		Comment comm=new Comment();
		comm.setContent(comment.getContent());
		comm.setPost(comment.getPost());
		comm.setUser(comment.getUser());
		return commentRepository.save(comm);
	}
	public List<Comment> getAllComment(){
		return commentRepository.findAll();
	}
	public Comment getCommentById(Long id) {
		return commentRepository.findById(id).orElse(null);
	}
	public Comment updateComment(Long id, CommentDTO comment) {
		Comment comm=new Comment();
		comm.setContent(comment.getContent());
		comm.setPost(comment.getPost());
		comm.setUser(comment.getUser());
		return commentRepository.save(comm);
	}
	public void deleteComment(Long id) {
		commentRepository.deleteById(id);
	}

}

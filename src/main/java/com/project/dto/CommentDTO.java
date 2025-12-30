package com.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CommentDTO {
	
	@NotBlank(message = "Comment cannot be empty")
	private String content;
	
	@NotNull(message = "PostID should be valid")
	private Long postId;
	
	@NotNull(message = "userId should be valid")
	private Long userId;

	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getPostId() {
		return postId;
	}
	public void setPostId(Long postId) {
		this.postId = postId;
	}
	
	

}

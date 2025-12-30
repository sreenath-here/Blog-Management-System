package com.project.dto;

import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PostDTO {

	@Schema(description = "Title of the post")
	@NotBlank(message = "Title cannot be empty")
	private String title;

	@Schema(description = "Content of the post")
	@NotBlank(message = "Content cannot be empty")
	private String content;

	@Schema(description = "ID of the authoring user", type = "integer", // helps Swagger UI render it as an integer
			format = "int64", // marks it as a Long
			example = "0" // prevents 9007199254740991
	)
	@NotNull(message = "Use Proper User ID")
	private Long userId;

	@Schema(description = "ID of the category this post belongs to", 
			type = "integer", 
			format = "int64", 
			example = "0")
	@NotNull(message = "Category is mandatory")
	private Long categoryId;

	@Schema(description = "List of tag names to attach to the post")
	private List<String> tags;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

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

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public List<String> getTags() {
		return tags;
	}

	public void setTags(List<String> tags) {
		this.tags = tags;
	}

}

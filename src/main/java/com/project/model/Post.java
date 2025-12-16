package com.project.model;

import jakarta.persistence.*;
import java.util.*;


@com.fasterxml.jackson.annotation.JsonIdentityInfo(
  generator = com.fasterxml.jackson.annotation.ObjectIdGenerators.PropertyGenerator.class,
  property = "id"
)

@Entity
@Table(name = "posts")
public class Post {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;

	private String content;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name="category_id")
	private Category category;
	
	@OneToMany(mappedBy="post",cascade = CascadeType.ALL)
	@com.fasterxml.jackson.annotation.JsonIgnore
	private List<Comment> comments;
	
	@ManyToMany
	@JoinTable(
			name="post_tgs",
			joinColumns = @JoinColumn(name="post_id"),
			inverseJoinColumns = @JoinColumn(name="tag_id")
			)
	private Set<Tag> tags;
	// Constructors
	public Post() {

	}

	public Post(Long id, String title, String content, User user, Category category, List<Comment> comments,
			Set<Tag> tags) {
		super();
		this.id = id;
		this.title = title;
		this.content = content;
		this.user = user;
		this.category = category;
		this.comments = comments;
		this.tags = tags;
	}


	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}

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

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Comment> getComments() {
		return comments;
	}


	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}


	public Set<Tag> getTags() {
		return tags;
	}


	public void setTags(Set<Tag> tags) {
		this.tags = tags;
	}


	public Category getCategory() {
		return category;
	}


	public void setCategory(Category category) {
		this.category = category;
	}

	

}

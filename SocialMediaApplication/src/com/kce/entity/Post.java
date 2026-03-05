package com.kce.entity;

import java.util.ArrayList;
import java.util.List;

public class Post {
    private int id;
    private String content;
    private User author;
    private int likes=0;
    private List<Comment>comments=new ArrayList<>();
	public Post(int id, String content, User author) {
		super();
		this.id = id;
		this.content = content;
		this.author = author;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public User getAuthor() {
		return author;
	}
	public void setAuthor(User author) {
		this.author = author;
	}
	public int getLikes() {
		return likes;
	}
	public void setLikes(int likes) {
		this.likes = likes;
	}
	public List<Comment> getComments() {
		return comments;
	}
	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}
	public void likePost()
	{
		likes++;
	}
}

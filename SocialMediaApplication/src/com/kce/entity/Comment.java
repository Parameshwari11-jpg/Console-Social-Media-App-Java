package com.kce.entity;

public class Comment {
    private String text;
    private User user;
	public Comment(String text, User user) {
		super();
		this.text = text;
		this.user = user;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
    
}

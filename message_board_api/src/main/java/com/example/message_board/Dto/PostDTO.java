package com.example.message_board.dto;

import com.example.message_board.Entity.Post;

import java.util.Date;

// Data Transfer Object for the Post entity
public class PostDTO {

    private Integer id;
    private String content;
    private Date createdAt;
    private Integer userId;
    private String username;

    // Constructors
    public PostDTO() {
    }

    public PostDTO(Post post) {
        this.id = post.getId();
        this.content = post.getContent();
        this.createdAt = post.getCreatedAt();
        // Safely map the user information
        if (post.getUser() != null) {
            this.userId = post.getUser().getId();
            this.username = post.getUser().getUsername();
        } else {
            // Handle cases where the user might be null
            this.userId = null;
            this.username = "[deleted user]";
        }
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

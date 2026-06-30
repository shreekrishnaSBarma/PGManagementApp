package com.example.pgmanagementapp.models;

import java.util.Date;
import java.util.List;

public class CommunityPost {
    private String id;
    private String userId;
    private String userName;
    private String userAvatarUrl;
    private String title;
    private String description;
    private String category; // "Maintenance", "Lost & Found", "Info", "General"
    private String imageUrl;
    private Date timestamp;
    private boolean resolved;
    private int commentCount;
    private List<String> likedBy;

    public CommunityPost() {
        // Default constructor for Firestore
        this.timestamp = new Date();
        this.resolved = false;
        this.commentCount = 0;
    }

    public CommunityPost(String userId, String userName, String title, String description, String category) {
        this.userId = userId;
        this.userName = userName;
        this.title = title;
        this.description = description;
        this.category = category;
        this.timestamp = new Date();
        this.resolved = false;
        this.commentCount = 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserAvatarUrl() { return userAvatarUrl; }
    public void setUserAvatarUrl(String userAvatarUrl) { this.userAvatarUrl = userAvatarUrl; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }

    public int getCommentCount() { return commentCount; }
    public void setCommentCount(int commentCount) { this.commentCount = commentCount; }

    public List<String> getLikedBy() { return likedBy; }
    public void setLikedBy(List<String> likedBy) { this.likedBy = likedBy; }
}


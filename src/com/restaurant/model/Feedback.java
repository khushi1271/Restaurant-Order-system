package com.restaurant.model;

public class Feedback {
    private int id;
    private int userId;
    private int rating;
    private String comments;

    public Feedback(int id, int userId, int rating, String comments) {
        this.id = id;
        this.userId = userId;
        this.rating = rating;
        this.comments = comments;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}

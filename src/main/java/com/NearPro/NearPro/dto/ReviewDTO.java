package com.NearPro.NearPro.dto;

public class ReviewDTO {

    private int id;
    private int rating;
    private String comment;
    private UserDTO customer;
    private UserDTO provider;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) {
        this.comment = comment;
    }

    public UserDTO getCustomer() { return customer; }
    public void setCustomer(UserDTO customer) {
        this.customer = customer;
    }

    public UserDTO getProvider() { return provider; }
    public void setProvider(UserDTO provider) {
        this.provider = provider;
    }
}
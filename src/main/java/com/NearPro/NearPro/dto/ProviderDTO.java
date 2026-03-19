package com.NearPro.NearPro.dto;

public class ProviderDTO {

    private int id;
    private String skill;
    private String bio;
    private double rating;
    private double pricePerHour;
    private boolean isVerified;
    private UserDTO user;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean isVerified) {
        this.isVerified = isVerified;
    }

    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }
}
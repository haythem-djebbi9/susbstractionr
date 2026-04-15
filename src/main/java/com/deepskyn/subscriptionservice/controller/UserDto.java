package com.deepskyn.subscriptionservice.controller;

public class UserDto {
    private String id;
    private String email;
    private Boolean premium;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Boolean getPremium() { return premium; }
    public void setPremium(Boolean premium) { this.premium = premium; }
}
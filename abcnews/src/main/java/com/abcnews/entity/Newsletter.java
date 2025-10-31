package com.abcnews.entity;

public class Newsletter {
    private String email;
    private boolean enabled;

    // Constructor, Getters và Setters
    public Newsletter() {
    }

    public Newsletter(String email, boolean enabled) {
        this.email = email;
        this.enabled = enabled;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
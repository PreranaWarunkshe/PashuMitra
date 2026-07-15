package com.pashumitra.dto.response;

import com.pashumitra.entity.User;

public class UserResponse {

    private boolean success;
    private String message;
    private User user;

    // Default Constructor
    public UserResponse() {
    }

    // Parameterized Constructor
    public UserResponse(boolean success, String message, User user) {
        this.success = success;
        this.message = message;
        this.user = user;
    }

    // Getters and Setters

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
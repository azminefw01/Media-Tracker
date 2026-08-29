package com.mt.auth;

import com.mt.model.User;

public class UserSession {
    private User currentUser;

    public UserSession(User currentUser) {
        this.currentUser = currentUser;
    }

    public UserSession() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public Long getCurrentUserId() {
        if (currentUser == null) {
            throw new IllegalStateException("No User is logged in right now!");
        }

        return currentUser.getUserId();
    }

    public String getCurrentUserUsername() {
        if (currentUser == null) {
            throw new IllegalStateException("No User is logged in right now!");
        }

        return currentUser.getUsername();
    }

    public String getCurrentUserEmail() {
        if (currentUser == null) {
            throw new IllegalStateException("No User is logged in right now!");
        }

        return currentUser.getEmail();
    }

    public void login (User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null!");
        }

        this.currentUser = user;
    }

    public void logout() {
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}

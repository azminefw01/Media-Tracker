package com.mt.authentication;

import com.mt.model.User;

public class UserSession {
    private User currentUser;

    public UserSession(User currentUser) {
        this.currentUser = currentUser;
    }

    public User getCurrentUser() {
        if (currentUser == null) {
            throw new IllegalStateException("No User is logged in right now!");
        }

        return currentUser;
    }

    public Long getCurrentUserId() {
        if (currentUser == null) {
            throw new IllegalStateException("No User is logged in right now!");
        }

        return currentUser.getUserId();
    }

    public String getCurrentUserName() {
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

    public void logout() {
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}

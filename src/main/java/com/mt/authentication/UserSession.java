package com.mt.authentication;

import com.mt.model.User;

public class UserSession {
    private User currentUser;

    public UserSession(User currentUser) {
        this.currentUser = currentUser;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public Long getCurrentUserId() {
        return currentUser.getUserId();
    }

    public String getCurrentUserName() {
        return currentUser.getUsername();
    }

    public String getCurrentUserEmail() {
        return currentUser.getEmail();
    }

    public void logout() {
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}

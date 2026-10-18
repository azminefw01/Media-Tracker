
package com.mt.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class User {

    private Long userId;
    private String username;
    private String email;
    private String passwordHash;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor for creating a new user
    public User(String username, String email, String passwordHash) {
        this.setUsername(username);
        this.setEmail(email);
        this.setPasswordHash(passwordHash);

        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    // Constructor for reconstructing a user from MySQL
    public User(Long userId, String username, String email,
                String passwordHash, LocalDateTime createdAt,
                LocalDateTime updatedAt) {

        this.userId = Objects.requireNonNull(
                userId, "User ID cannot be null"
        );

        this.username = Objects.requireNonNull(
                username, "Username cannot be null"
        );

        this.email = Objects.requireNonNull(
                email, "Email cannot be null"
        );

        this.passwordHash = Objects.requireNonNull(
                passwordHash, "Password hash cannot be null"
        );

        this.createdAt = Objects.requireNonNull(
                createdAt, "CreatedAt cannot be null"
        );

        this.updatedAt = Objects.requireNonNull(
                updatedAt, "UpdatedAt cannot be null"
        );
    }

    // Getters and setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        validateUsername(username);
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = Objects.requireNonNull(
                passwordHash, "Password hash cannot be null"
        );
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = Objects.requireNonNull(
                updatedAt, "UpdatedAt cannot be null"
        );
    }

    // Username validation

    private void validateUsername(String username) {
        if (username == null) {
            throw new IllegalArgumentException(
                    "Username cannot be null!"
            );
        }

        if (username.length() < 6) {
            throw new IllegalArgumentException(
                    "Username must be at least 6 characters long!"
            );
        }

        if (!username.matches("^[A-Za-z0-9_]+$")) {
            throw new IllegalArgumentException(
                    "Username may contain only letters, numbers, and underscores!"
            );
        }
    }

    // Email validation

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Email cannot be null or blank!"
            );
        }

        if (!email.matches(
                "^[A-Za-z0-9_+.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$"
        )) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address!"
            );
        }
    }

    // Object identity

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof User user)) {
            return false;
        }

        // Unsaved users have no persistent identity yet
        return userId != null && userId.equals(user.userId);
    }

    @Override
    public int hashCode() {
        // Stable across the transition from unsaved to persisted
        return User.class.hashCode();
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}

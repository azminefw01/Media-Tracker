package com.mt.service;

import com.mt.model.User;
import com.mt.repository.UserRepository;
import com.mt.util.PasswordHasher;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class UserServiceLogic implements UserService {

    private UserRepository userRepository;
    private PasswordHasher passwordHasher;

    public UserServiceLogic(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }


    @Override
    public User createUser(String username, String email, String password) {
        if (username.isBlank() || email.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Username or email or password cannot be blank");
        }

        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists! Please choose a different username");
        }

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("This email is taken! Please choose a different email");
        }

        String passwordHash = passwordHasher.hashPassword(password);

        User user = new User(username, email, passwordHash);

        return userRepository.save(user);
    }


    @Override
    public Optional<User> findUserById(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("UserId cannot be null!");
        }

        return userRepository.findById(userId);
    }

    @Override
    public List<User> findAllUsers() {
        List<User> userList = userRepository.findAll();

        if (userList.isEmpty()) {
            throw new IllegalArgumentException("No users found!");
        }

        return userRepository.findAll();
    }


    @Override
    public User updateUser(User user) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid User!");
        }

        if (!userRepository.existsById(user.getUserId())) {
            throw new IllegalArgumentException("User with ID " + user.getUserId() + " does not exist");
        }

        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.update(user);
    }


    @Override
    public boolean deleteUserById(Long userId) {
        boolean deleted = userRepository.deleteById(userId);

        if (!deleted) {
            throw new IllegalArgumentException("User with ID " + userId + " does not exist");
        }

        return true;
    }

    @Override
    public boolean deleteUserByUser(User user) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid user");
        }

        if (!userRepository.existsById(user.getUserId())) {
            throw new IllegalArgumentException("Failed to delete user  " + user.getUsername());
        }

        return userRepository.deleteByUser(user);
    }


    @Override
    public User changeUsername(User user, String newUsername) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid user!");
        }

        if (newUsername == null || newUsername.isBlank()) {
            throw new IllegalArgumentException("New username cannot be blank!");
        }

        if (newUsername.equals(user.getUsername())) {
            throw new IllegalArgumentException("New username cannot be the same as the old username!");
        }

        if (userRepository.existsByUsername(newUsername)) {
            throw new IllegalArgumentException("Username already exists! Please choose a different username");
        }

        user.setUsername(newUsername);

        return updateUser(user);
    }

    @Override
    public User changeEmail(User user, String newEmail) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid user!");
        }

        if (newEmail == null || newEmail.isBlank()) {
            throw new IllegalArgumentException("New email cannot be blank!");
        }

        if (newEmail.equals(user.getEmail())) {
            throw new IllegalArgumentException("New email cannot be the same as the old email!");
        }

        if (userRepository.existsByEmail(newEmail)) {
            throw new IllegalArgumentException("This email is taken! Please choose a different email");
        }

        user.setEmail(newEmail);

        return updateUser(user);
    }

    @Override
    public User changePassword(User user, String currentPassword, String newPassword) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid user!");
        }

        if (currentPassword == null || currentPassword.isBlank()) {
            throw new IllegalArgumentException("Current password cannot be blank!");
        }

        if (newPassword == null || newPassword.isBlank()) {
            throw new IllegalArgumentException("New password cannot be blank!");
        }

        if (!passwordHasher.validatePassword(currentPassword, user.getPasswordHash())) {
            throw new IllegalArgumentException("Current password is incorrect!");
        }

        if (passwordHasher.validatePassword(newPassword, user.getPasswordHash())) {
            throw new IllegalArgumentException("New password cannot be the same as the old password!");
        }

        String newPasswordHash = passwordHasher.hashPassword(newPassword);

        user.setPasswordHash(newPasswordHash);

        return updateUser(user);
    }
}

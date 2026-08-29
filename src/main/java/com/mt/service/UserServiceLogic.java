package com.mt.service;

import com.mt.auth.AuthorizationException;
import com.mt.auth.AuthorizationService;
import com.mt.auth.UserSession;
import com.mt.model.User;
import com.mt.repository.UserRepository;
import com.mt.util.PasswordHasher;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class UserServiceLogic implements UserService {

    private UserRepository userRepository;
    private PasswordHasher passwordHasher;
    private UserSession userSession;
    private AuthorizationService authorizationService;

    public UserServiceLogic(UserRepository userRepository, PasswordHasher passwordHasher,  UserSession userSession, AuthorizationService authorizationService) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.userSession = userSession;
        this.authorizationService = authorizationService;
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
        // Will turn this into an admin operation

        if (userId == null) {
            throw new IllegalArgumentException("UserId cannot be null!");
        }

        return userRepository.findById(userId);
    }

    @Override
    public List<User> findAllUsers() {
        // Will turn this into an admin operation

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

        User existingUser = userRepository.findById(user.getUserId()).orElse(null);

        authorizationService.requireOwner(existingUser);

        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.update(user);
    }


    @Override
    public boolean deleteCurrentUser() {
        User currentUser = userSession.getCurrentUser();

        if (currentUser == null || currentUser.getUserId() == null) {
            throw new AuthorizationException("You are not logged in!");
        }

        if (!userRepository.existsById(currentUser.getUserId())) {
            throw new IllegalArgumentException("User with ID " + currentUser.getUserId() + " does not exist");
        }

        return userRepository.deleteById(currentUser.getUserId());
    }

    @Override
    public boolean deleteUserByUser(User user) {
        // Will turn this into admin operation

        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid user");
        }

        if (!userRepository.existsById(user.getUserId())) {
            throw new IllegalArgumentException("Failed to delete user  " + user.getUsername());
        }

        if (userSession.getCurrentUser() == null || userSession.getCurrentUserId() == null) {
            throw new AuthorizationException("No user is lopgged in!");
        }

        authorizationService.requireOwner(user);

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

        authorizationService.requireOwner(user);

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

        authorizationService.requireOwner(user);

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

        authorizationService.requireOwner(user);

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

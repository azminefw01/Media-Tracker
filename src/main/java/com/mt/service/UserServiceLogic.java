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

    public UserServiceLogic(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    public UserServiceLogic(UserRepository userRepository, PasswordHasher passwordHasher,  UserSession userSession) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.userSession = userSession;
    }


    // C

    @Override
    public User createUser(String username, String email, String password) {
        if (username == null || email == null || password == null) {
            throw new IllegalArgumentException("Username or email or password cannot be null!");
        }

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


    // R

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
            System.out.println("No users found in the database!");
            return userList;
        }

        return userList;
    }


    // U

    private User updateCurrentUser(User currentUser) {
        if (currentUser == null) {
            throw new IllegalArgumentException("User cannot be null!");
        }

        currentUser.setUpdatedAt(LocalDateTime.now());

        User updatedUser = userRepository.update(currentUser);

        if (updatedUser == null) {
            throw new IllegalStateException("No user found!");
        }

        userSession.setCurrentUser(updatedUser);

        return updatedUser;
    }


    // D

    @Override
    public boolean deleteCurrentUser() {
        User currentUser = userSession.getCurrentUser();

        if (currentUser == null || currentUser.getUserId() == null) {
            throw new AuthorizationException("You are not logged in!");
        }

        if (!userRepository.existsById(currentUser.getUserId())) {
            throw new IllegalArgumentException("User with ID " + currentUser.getUserId() + " does not exist");
        }

        if (userRepository.deleteById(currentUser.getUserId())) {
            userSession.logout();
            return true;
        }

        return false;
    }

//    @Override
//    public boolean deleteUserByUser(User user) {
//        // Will turn this into admin operation
//
//        if (user == null || user.getUserId() == null) {
//            throw new IllegalArgumentException("Invalid user");
//        }
//
//        if (!userRepository.existsById(user.getUserId())) {
//            throw new IllegalArgumentException("Failed to delete user  " + user.getUsername());
//        }
//
//        if (userSession.getCurrentUser() == null || userSession.getCurrentUserId() == null) {
//            throw new AuthorizationException("No user is lopgged in!");
//        }
//
//        return userRepository.deleteByUser(user);
//    }


    // Action methods

    @Override
    public User changeUsername(String newUsername) {
        if (userSession.getCurrentUser() == null) {
            throw new AuthorizationException("No user logged in!");
        }

        User currentUser = userRepository.findById(userSession.getCurrentUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));

        if (newUsername == null || newUsername.isBlank()) {
            throw new IllegalArgumentException("New username cannot be empty!");
        }

        if (newUsername.equals(currentUser.getUsername())) {
            throw new IllegalArgumentException("New username cannot be the same as the old username!");
        }

        if (userRepository.existsByUsername(newUsername)) {
            throw new IllegalArgumentException("Username already exists! Please choose a different username");
        }

        currentUser.setUsername(newUsername);

        return updateCurrentUser(currentUser);
    }

    @Override
    public User changeEmail(String newEmail) {
        if (userSession.getCurrentUser() == null) {
            throw new AuthorizationException("No user logged in!");
        }

        User currentUser = userRepository.findById(userSession.getCurrentUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));

        if (newEmail == null || newEmail.isBlank()) {
            throw new IllegalArgumentException("New email cannot be empty!");
        }


        if (newEmail.equals(currentUser.getEmail())) {
            throw new IllegalArgumentException("New email cannot be the same as the old email!");
        }

        if (userRepository.existsByEmail(newEmail)) {
            throw new IllegalArgumentException("This email is taken! Please choose a different email");
        }

        currentUser.setEmail(newEmail);

        return updateCurrentUser(currentUser);
    }

    @Override
    public User changePassword(String currentPassword, String newPassword) {
        if (userSession.getCurrentUser() == null) {
            throw new AuthorizationException("No user logged in!");
        }

        User currentUser = userRepository.findById(userSession.getCurrentUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));

        if (currentPassword == null || currentPassword.isBlank()) {
            throw new IllegalArgumentException("Current password cannot be empty!");
        }

        if (newPassword == null || newPassword.isBlank()) {
            throw new IllegalArgumentException("New password cannot be blank!");
        }

        if (!passwordHasher.validatePassword(currentPassword, currentUser.getPasswordHash())) {
            throw new IllegalArgumentException("Current password is incorrect!");
        }

        if (passwordHasher.validatePassword(newPassword, currentUser.getPasswordHash())) {
            throw new IllegalArgumentException("New password cannot be the same as the old password!");
        }

        String newPasswordHash = passwordHasher.hashPassword(newPassword);

        currentUser.setPasswordHash(newPasswordHash);

        return updateCurrentUser(currentUser);
    }
}

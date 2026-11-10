package com.mt.controller;

import com.mt.model.User;
import com.mt.service.UserService;

import java.util.List;
import java.util.Optional;

public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public User createUser(String username, String email, String password) {
        return userService.createUser(username, email, password);
    }

    public Optional<User> findUserById(Long userId) {
        return userService.findUserById(userId);
    }

    public List<User>  findAllUsers() {
        return userService.findAllUsers();
    }

    public boolean  deleteCurrentUser() {
        return userService.deleteCurrentUser();
    }

    public User changeUsername(String newUsername) {
        return userService.changeUsername(newUsername);
    }

    public User changeEmail(String newEmail) {
        return userService.changeEmail(newEmail);
    }

    public User changePassword(String currentPassword, String newPassword) {
        return userService.changePassword(currentPassword, newPassword);
    }

}

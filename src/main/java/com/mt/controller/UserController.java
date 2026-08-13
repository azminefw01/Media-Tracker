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

    public User createUser(User user) {
        return userService.createUser(user);
    }

    public User updateUser(User user) {
        return userService.updateUser(user);
    }

    public Optional<User> findUserById(Long userId) {
        return userService.findUserById(userId);
    }

    public List<User>  findAllUsers() {
        return userService.findAllUsers();
    }

    public boolean deleteUserById(Long userId) {
        return userService.deleteUserById(userId);
    }

    public boolean deleteByUser(User user) {
        return userService.deleteByUser(user);
    }
}

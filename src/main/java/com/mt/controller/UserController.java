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

    public User createUser(String username, String email, String passwordHash) {
        return userService.createUser(username, email, passwordHash);
    }

//    public User updateUser(User user) {
//        return userService.updateCurrentUser(user);
//    }

    public Optional<User> findUserById(Long userId) {
        return userService.findUserById(userId);
    }

    public List<User>  findAllUsers() {
        return userService.findAllUsers();
    }

//    public boolean deleteUserById(Long userId) {
//        return userService.deleteUserById(userId);
//    }

//    public boolean deleteByUser(User user) {
//        return userService.deleteUserByUser(user);
//    }
}

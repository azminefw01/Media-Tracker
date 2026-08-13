package com.mt.service;

import com.mt.model.User;
import com.mt.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserServiceLogic implements UserService {

    private UserRepository userRepository;

    public UserServiceLogic(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser (User user) {
        if (user.getUsername().isBlank() || user.getEmail().isBlank() || user.getPasswordHash().isBlank()) {
            throw new IllegalArgumentException("Username or email or password cannot be blank");
        } else {
            return userRepository.save(user);
        }
    }

    @Override
    public User updateUser (User user) {
        if (user.getUsername().isBlank() || user.getEmail().isBlank() || user.getPasswordHash().isBlank() || user.getUserId() == null) {
            throw new IllegalArgumentException("Error! user does not exist");
        } else {
            return userRepository.update(user);
        }
    }

    @Override
    public Optional<User> findUserById(Long userId) {
        return Optional.empty();
    }

    @Override
    public List<User> findAllUsers() {
        return List.of();
    }

    @Override
    public boolean deleteUserById(Long userId) {
        return false;
    }

    @Override
    public boolean deleteByUser(User user) {
        return false;
    }
}

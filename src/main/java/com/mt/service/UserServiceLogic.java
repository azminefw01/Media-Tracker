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
        if (user.getUsername().isBlank() || user.getEmail().isBlank() || user.getPasswordHash().isBlank()) {
            throw new IllegalArgumentException("Username or email or password cannot be blank");
        }

        if (user.getUserId() == null) {
            throw new IllegalArgumentException(user.getUserId() + " cannot be null");
        }

        if (!userRepository.existsById(user.getUserId())) {
            throw new IllegalArgumentException("User with ID " + user.getUserId() + " does not exist");
        }

        return userRepository.update(user);
    }

    @Override
    public Optional<User> findUserById(Long userId) {
        return userRepository.findById(userId);
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public boolean deleteUserById(Long userId) {
//        if (!userRepository.existsById(userId)) {
//            throw new IllegalArgumentException("Failed to delete user with ID " + userId);
//        } else {
//            return userRepository.deleteById(userId);
//        }

        boolean deleted = userRepository.deleteById(userId);

        if (!deleted) {
            throw new IllegalArgumentException("User with ID " + userId + " does not exist");
        }

        return true;
    }

    @Override
    public boolean deleteByUser(User user) {
//        if (!userRepository.existsById(user.getUserId())) {
//            throw new IllegalArgumentException("Failed to delete user  " + user.getUsername());
//        } else {
//            return userRepository.deleteByUser(user);
//        }

        boolean deleted = userRepository.deleteByUser(user);

        if (!deleted) {
            throw new IllegalArgumentException("User with ID " + user.getUserId() + " does not exist");
        }

        return true;
    }
}

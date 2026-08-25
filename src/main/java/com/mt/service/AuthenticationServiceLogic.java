package com.mt.service;

import com.mt.model.User;
import com.mt.repository.UserRepository;
import com.mt.util.PasswordHasher;

import javax.naming.AuthenticationException;
import java.util.Optional;

public class AuthenticationServiceLogic implements AuthenticationService {

    private UserRepository userRepository;
    private PasswordHasher passwordHasher;

    public AuthenticationServiceLogic(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    public User login(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Please enter a valid username!");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Please enter a valid password!");
        }

        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid username or password!");
        }

        User user = userOptional.get();

        boolean valid = passwordHasher.validatePassword(password, user.getPasswordHash());

        if (!valid) {
            throw new IllegalArgumentException("Invalid username or password!");
        }

        return user;
    }

}

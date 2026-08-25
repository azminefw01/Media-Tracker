package com.mt.service;

import com.mt.model.User;
import com.mt.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public interface UserService {

    // C
    User createUser (String username, String email, String passwordHash);


    // R
    Optional<User> findUserById(Long userId);

    List<User> findAllUsers();


    // U
    User updateUser (User user);


    // D
    boolean  deleteUserById(Long userId);

    boolean deleteUserByUser(User user);


    // Action methods
    User changeUsername(User user, String newUsername);

    User changeEmail(User user, String newEmail);

    User changePassword(User user, String currentPassword, String newPassword);
}

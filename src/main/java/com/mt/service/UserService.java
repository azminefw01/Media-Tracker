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
//    User updateCurrentUser (User currentUser);


    // D
    boolean  deleteCurrentUser();

//    boolean deleteUserByUser(User user);


    // Action methods
    User changeUsername(String newUsername);

    User changeEmail(String newEmail);

    User changePassword(String currentPassword, String newPassword);
}

package com.mt.service;

import com.mt.model.User;
import com.mt.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User createUser (String username, String email, String passwordHash);

    User updateUser (User user);

    Optional<User> findUserById(Long userId);

    List<User> findAllUsers();

    boolean  deleteUserById(Long userId);

    boolean deleteByUser(User user);
}

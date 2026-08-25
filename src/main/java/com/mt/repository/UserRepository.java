package com.mt.repository;

import com.mt.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    // C

    User save(User user);


    // R

    List<User> findAll();

    Optional<User> findById(Long userId);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);


    // U

    User update(User user);


    // D

    boolean deleteById(Long userId);

    boolean deleteByUser(User user);


    // Helper method

    boolean existsById(Long userId);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}

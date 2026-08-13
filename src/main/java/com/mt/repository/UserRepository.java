package com.mt.repository;

import com.mt.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    User save(User user);

    User update(User user);

    List<User> findAll();

    Optional<User> findById(Long userId);

    boolean deleteById(Long userId);

    boolean deleteByUser(User user);

    boolean existsById(Long userId);
}

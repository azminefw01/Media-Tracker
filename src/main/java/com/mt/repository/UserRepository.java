package com.mt.repository;

import com.mt.model.User;

import java.util.List;

public interface UserRepository {

    User save(User user);

    User update(User user);

    List<User> findAll();

    User findById(int userId);

    boolean deleteById(int userId);

    boolean deleteByUser(User user);

    boolean existsById(int userId);
}

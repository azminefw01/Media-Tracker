package com.mt.service;

import com.mt.model.User;
import com.mt.repository.UserRepository;

import java.util.List;

public interface UserService {

    User create (User user);

    User update (User user);

    User findById(Long userId);

    List<User> findAll();

    boolean  deleteById(Long userId);

    boolean deleteByUser(User user);
}

package com.mt.service;

import com.mt.model.User;

import java.util.Optional;

public interface AuthenticationService {

    User login(String username, String password);
}

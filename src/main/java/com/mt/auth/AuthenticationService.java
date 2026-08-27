package com.mt.auth;

import com.mt.model.User;

public interface AuthenticationService {

    User login(String username, String password);
}

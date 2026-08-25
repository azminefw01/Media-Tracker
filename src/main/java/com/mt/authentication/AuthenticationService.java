package com.mt.authentication;

import com.mt.model.User;

public interface AuthenticationService {

    User login(String username, String password);
}

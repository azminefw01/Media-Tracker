package com.mt.auth;

import com.mt.model.User;
import com.mt.model.UserMedia;

public interface AuthorizationService {

    boolean isOwner(UserMedia userMedia);

    boolean isOwner(User user);

    void requireOwner(UserMedia userMedia);

    void requireOwner(User user);

    void requireLogin();
}

package com.mt.auth;

import com.mt.model.UserMedia;

public interface AuthorizationService {

    boolean isOwner(UserMedia userMedia);

    void requireOwner(UserMedia userMedia);
}

package com.mt.auth;

import com.mt.model.UserMedia;
import com.mt.repository.UserRepository;
import com.mt.util.PasswordHasher;

public class AuthorizationServiceLogic implements AuthorizationService {

    private UserSession userSession;
    private UserRepository userRepository;
    private PasswordHasher passwordHasher;

    public AuthorizationServiceLogic(UserSession userSession) {
        this.userSession = userSession;
    }

    @Override
    public boolean isOwner(UserMedia userMedia) {
        if (userMedia == null) {
            throw new AuthorizationException("userMedia is null");
        }

        if (userSession.getCurrentUser() == null) {
            throw new AuthorizationException("No user is logged in!");
        }

        if (userMedia.getUserId() == null) {
            throw new AuthorizationException("No user found for this media!");
        }

        if (userMedia.getUserId().equals(userSession.getCurrentUserId())) {
            return true;
        }

        return false;
    }

    @Override
    public void requireOwner(UserMedia userMedia) {
        if (userMedia == null) {
            throw new AuthorizationException("userMedia is null!");
        }

        if (userSession.getCurrentUser() == null) {
            throw new AuthorizationException("No user is logged in!");
        }

        if (userMedia.getUserId() == null) {
            throw new AuthorizationException("No user found for this media!");
        }

        if (userMedia.getUserId().equals(userSession.getCurrentUserId())) {
            System.out.println("Correct User is logged in!");
        }
    }
}

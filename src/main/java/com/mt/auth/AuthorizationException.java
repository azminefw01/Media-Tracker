package com.mt.auth;

public class AuthorizationException extends RuntimeException {
    public AuthorizationException(String message) {
        super(message + " Unauthorized User Error!");
    }
}

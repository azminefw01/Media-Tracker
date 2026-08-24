package com.mt.util;


public interface PasswordHasher {

    String hashPassword (String password);

    boolean validatePassword (String password, String hashedPassword);
}

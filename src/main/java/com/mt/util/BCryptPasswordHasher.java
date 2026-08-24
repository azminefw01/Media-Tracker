package com.mt.util;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class BCryptPasswordHasher implements PasswordHasher {

    @Override
    public String hashPassword(String password) {
        return BCrypt.withDefaults()
                .hashToString(12, password.toCharArray());
    }

    @Override
    public boolean validatePassword(String password, String hashedPassword) {
        return BCrypt.verifyer()
                .verify(password.toCharArray(), hashedPassword)
                .verified;
    }
}

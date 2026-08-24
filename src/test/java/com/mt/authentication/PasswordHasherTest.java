package com.mt.authentication;

import com.mt.util.BCryptPasswordHasher;
import com.mt.util.PasswordHasher;

public class PasswordHasherTest {

    public static void main(String[] args) {

        PasswordHasher passwordHasher =
                new BCryptPasswordHasher();

        String password = "MyTestingPassword";

        String hash =
                passwordHasher.hashPassword(password);

        System.out.println("Password: " + password);
        System.out.println("Hash: " + hash);

        System.out.println(
                "Correct password: " +
                        passwordHasher.validatePassword(
                                password,
                                hash
                        )
        );

        System.out.println(
                "Wrong password: " +
                        passwordHasher.validatePassword(
                                "WrongPassword",
                                hash
                        )
        );
    }
}
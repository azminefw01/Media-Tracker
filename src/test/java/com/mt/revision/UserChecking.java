package com.mt.revision;

import com.mt.auth.AuthenticationService;
import com.mt.auth.AuthenticationServiceLogic;
import com.mt.auth.AuthorizationException;
import com.mt.auth.UserSession;
import com.mt.config.DatabaseConnection;
import com.mt.controller.UserController;
import com.mt.repository.JdbcUserRepository;
import com.mt.repository.UserRepository;
import com.mt.service.UserService;
import com.mt.service.UserServiceLogic;
import com.mt.util.BCryptPasswordHasher;
import com.mt.util.PasswordHasher;

import javax.security.sasl.AuthenticationException;
import java.sql.Connection;

public class UserChecking {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            UserRepository userRepo = new JdbcUserRepository(connection);

            PasswordHasher passwordHasher = new BCryptPasswordHasher();
            UserSession currentUser = new UserSession();
            AuthenticationService authService = new AuthenticationServiceLogic(userRepo, passwordHasher);

            UserService userService = new UserServiceLogic(userRepo, passwordHasher, currentUser);

            UserController userController = new UserController(userService);

            userController.createUser("Disposable", "disposable@test.com", "password");

            try {
                currentUser.login(authService.login("Disposable", "password"));
                System.out.println("[SUCCESS] Logged in successfully!");
            } catch (AuthorizationException e) {
                System.out.println("[FAIL] Error logging in!");
                System.out.println(e.getMessage());
            }

            System.out.println();

            System.out.println("Current User: " + currentUser.getCurrentUserUsername());
            System.out.println("Current User email: " + currentUser.getCurrentUserEmail());

            System.out.println();

            try {
                userController.changeUsername("Alice123");
                userController.changePassword("password", "mysecret123");
                userController.changeEmail("alice@test.com");
                System.out.println("[SUCCESS] Successfully changed username and password!");
            } catch (AuthorizationException e) {
                System.out.println("[FAIL] Error changing username and password!");
                System.out.println(e.getMessage());
            }

            System.out.println();

            System.out.println("Current User: " + currentUser.getCurrentUserUsername());
            System.out.println("Current User email: " + currentUser.getCurrentUserEmail());

            System.out.println();

            currentUser.logout();

            try {
                currentUser.login(authService.login("Disposable", "password"));
                System.out.println("[FAIL] Old username and password still worked!");
            } catch (IllegalArgumentException e) {
                System.out.println("[SUCCESS] Login failed with previous username and password!");
                System.out.println(e.getMessage());
            }

            System.out.println();

            try {
                System.out.println("Current User: " + currentUser.getCurrentUserUsername());
            } catch (IllegalStateException e) {
                System.out.println("[SUCCESS] No user is logged in!");
                System.out.println(e.getMessage());
            }

            System.out.println();

            try {
                currentUser.login(authService.login("Alice123", "mysecret123"));
                System.out.println("[SUCCESS]  Logged in successfully!");
            } catch (IllegalArgumentException e) {
                System.out.println("[FAIL] Login failed with new username and password!");
                System.out.println(e.getMessage());
            }

            System.out.println();

            System.out.println("Current User: " + currentUser.getCurrentUserUsername());

            System.out.println();

            try {
                Long savedId = currentUser.getCurrentUserId();
                boolean deleted = userController.deleteCurrentUser();
                System.out.println("[SUCCESS] Deleted user: " + deleted);
                System.out.println("Current User: " + currentUser.isLoggedIn());
                System.out.println("User exists? " + userController.findUserById(savedId).isPresent());
            } catch (Exception e) {
                System.out.println("[FAIL] Error deleting user!");
                System.out.println(e.getMessage());
            }

            System.out.println();




        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

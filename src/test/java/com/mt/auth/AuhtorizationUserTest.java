package com.mt.auth;

import com.mt.repository.*;
import com.mt.model.*;
import com.mt.service.*;
import com.mt.auth.*;
import com.mt.util.*;
import com.mt.config.DatabaseConnection;

import java.sql.Connection;
import java.util.Scanner;

public class AuhtorizationUserTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            UserRepository userRepository = new JdbcUserRepository(connection);
            PasswordHasher passwordHasher = new BCryptPasswordHasher();

            Scanner scanner = new Scanner(System.in);

            UserSession userSession = new UserSession();

            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);

            UserService userServiceGuest = new UserServiceLogic(userRepository, passwordHasher,  userSession);

            User alice = userServiceGuest.createUser("Alice", "teste@test.com", "Secret123!");
            User bob = userServiceGuest.createUser("Bob", "test@test.com", "Secret456!");

            System.out.println("Enter Username: ");
            String username = scanner.nextLine();
            System.out.println("Enter Password: ");
            String password = scanner.nextLine();

            System.out.println();

            User authenticated = authenticationService.login(username, password);

            userSession.login(authenticated);

            System.out.println(authenticated);

            UserService userServiceLoggedIn = new UserServiceLogic(userRepository, passwordHasher, userSession);

            System.out.println();

            System.out.println("Test A: Update Test");

            try {
                User updated = userServiceLoggedIn.changeUsername("NewAlice");
                System.out.println(updated);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println();

            System.out.println("Test B: Delete Test");
            try {
                boolean result = userServiceLoggedIn.deleteCurrentUser();
                System.out.println(result);
                System.out.println(userRepository.findById(alice.getUserId()).get());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

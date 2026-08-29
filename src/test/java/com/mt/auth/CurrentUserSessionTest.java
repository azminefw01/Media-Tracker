//package com.mt.auth;
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.User;
//import com.mt.repository.JdbcUserRepository;
//import com.mt.repository.UserRepository;
//import com.mt.service.UserService;
//import com.mt.service.UserServiceLogic;
//import com.mt.util.BCryptPasswordHasher;
//import com.mt.util.PasswordHasher;
//
//import java.sql.Connection;
//
//public class CurrentUserSessionTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            PasswordHasher passwordHasher = new BCryptPasswordHasher();
//            UserService userService = new UserServiceLogic(userRepository, passwordHasher);
//            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);
//
//            User user = userService.createUser("Tester", "test@test.com", "Secret123!");
//
//            System.out.println("Created user: " + user);
//
//            System.out.println();
//
//            System.out.println("Logging in...");
//
//            User authenticated = authenticationService.login("Tester", "Secret123!");
//
//            UserSession currentUser = new UserSession(authenticated);
//
//            System.out.println();
//
//            System.out.println("Logged in? : " + currentUser.isLoggedIn());
//
//            System.out.println();
//
//            System.out.println("Current User: " + currentUser.getCurrentUser());
//
//            System.out.println();
//
//            currentUser.logout();
//
//            System.out.println("Logging out...");
//
//            System.out.println();
//
//            System.out.println("Logged in? : " + currentUser.isLoggedIn());
//
//            System.out.println();
//
//            System.out.println("Current User: " + currentUser.getCurrentUser());
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}

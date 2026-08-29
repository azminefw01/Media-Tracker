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
//import java.util.Scanner;
//
//public class LoginTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            PasswordHasher passwordHasher = new BCryptPasswordHasher();
//            UserService userService = new UserServiceLogic(userRepository, passwordHasher);
//            AuthenticationService authenticationService = new AuthenticationServiceLogic(userRepository, passwordHasher);
//            Scanner scanner = new Scanner(System.in);
//
//            User user = userService.createUser("Tester", "test@test.com", "Secret123!");
//
//            System.out.println(user);
//
//            System.out.println("Password: " + user.getPasswordHash());
//
//            System.out.println();
//
//            System.out.println("Enter Username: ");
//            String username = scanner.nextLine();
//            System.out.println("Enter Password: ");
//            String password = scanner.nextLine();
//
//            User authenticated = authenticationService.login(username, password);
//
//            System.out.println();
//
//            System.out.println("Authenticated User: " + authenticated);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}

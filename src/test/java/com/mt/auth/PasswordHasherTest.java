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
//
//public class PasswordHasherTest {
//
//    public static void main(String[] args) {
//
////        PasswordHasher passwordHasher =
////                new BCryptPasswordHasher();
////
////        String password = "MyTestingPassword";
////
////        String hash =
////                passwordHasher.hashPassword(password);
////
////        System.out.println("Password: " + password);
////        System.out.println("Hash: " + hash);
////
////        System.out.println(
////                "Correct password: " +
////                        passwordHasher.validatePassword(
////                                password,
////                                hash
////                        )
////        );
////
////        System.out.println(
////                "Wrong password: " +
////                        passwordHasher.validatePassword(
////                                "WrongPassword",
////                                hash
////                        )
////        );
//
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            PasswordHasher passwordHasher = new BCryptPasswordHasher();
//            UserService userService = new UserServiceLogic(userRepository, passwordHasher);
//
//            Scanner scanner = new Scanner(System.in);
//
//            User user = userService.createUser("Tester", "tester!test.com", "MySecretPassword123!");
//
//            System.out.println(user);
//
//            System.out.println();
//
//            System.out.println("Stored password: " + user.getPasswordHash());
//
//            System.out.println();
//
//            System.out.println("Correct password: " + passwordHasher.validatePassword("MySecretPassword123!", user.getPasswordHash()));
//
//            System.out.println();
//
//            System.out.println("Incorrect password : " + passwordHasher.validatePassword("asldalkd", user.getPasswordHash()));
//
//            System.out.println();
//
//            System.out.println("Current password? :");
//
//            String currentPassword = scanner.nextLine();
//
//            System.out.println("New password? :");
//
//            String newPassword = scanner.nextLine();
//
//            userService.changePassword(user, currentPassword, newPassword);
//
//            System.out.println();
//
//            System.out.println("After changing password");
//
//            System.out.println();
//
//            System.out.println(user);
//
//            System.out.println();
//
//            System.out.println("Stored password: " + user.getPasswordHash());
//
//            System.out.println();
//
//            System.out.println("Correct password : " + passwordHasher.validatePassword(newPassword, user.getPasswordHash()));
//
//            System.out.println();
//
//            System.out.println("Incorrect password : " + passwordHasher.validatePassword("asldalkd", user.getPasswordHash()));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
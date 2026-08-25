//package com.mt.service;
//
//
//import com.mt.config.DatabaseConnection;
//import com.mt.model.User;
//import com.mt.repository.JdbcUserRepository;
//import com.mt.repository.UserRepository;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class UserServiceTest {
//    public static void main(String[] args) {
//        try (Connection connection = DatabaseConnection.getConnection()) {
//            UserRepository userRepository = new JdbcUserRepository(connection);
//            UserService userService = new UserServiceLogic(userRepository);
//
//            User user = userService.createUser("username", "test@test.com", "password");
//
//            System.out.println(user);
//
//            userService.changeUsername(user, "new username");
//            userService.changePassword(user, "new password");
//            userService.changeEmail(user, "new email");
//
//            System.out.println(user);
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}

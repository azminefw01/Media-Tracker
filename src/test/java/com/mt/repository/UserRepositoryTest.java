package com.mt.repository;

import com.mt.config.DatabaseConnection;
import com.mt.model.User;

import java.sql.Connection;

public class UserRepositoryTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {

            JdbcUserRepository userRepository = new JdbcUserRepository(connection);

            User user = new User("tester # 1", "tester@test.com", "testpassword");

            User createdUser = userRepository.save(user);

            System.out.println("Saved User: ");
            System.out.println(createdUser);
            System.out.println("Generated user ID: " + createdUser.getUserId());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

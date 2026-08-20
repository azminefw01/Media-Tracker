package com.mt.repository;

import com.mt.config.DatabaseConnection;
import com.mt.model.User;

import java.sql.Connection;

public class UserRepositoryTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {

            JdbcUserRepository userRepository = new JdbcUserRepository(connection);

            User user = new User("tester # 1", "tester@test.com", "testpassword");
            User stay = new User("Stay", "stay@stay.com", "staypassword");

            User createdUser = userRepository.save(user);
            userRepository.save(stay);

            System.out.println("Saved User: ");
            System.out.println(createdUser);
            System.out.println("Generated user ID: " + createdUser.getUserId());

            System.out.println();

            userRepository.findAll().forEach(System.out::println);

            System.out.println();

            userRepository.deleteById(createdUser.getUserId());

            userRepository.findAll().forEach(System.out::println);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

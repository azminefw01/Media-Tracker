
package com.mt.revision;

import com.mt.config.DatabaseConnection;
import com.mt.model.User;
import com.mt.repository.JdbcUserRepository;
import com.mt.repository.UserRepository;

import java.sql.Connection;

public class DatabaseFailureChecking {

    public static void main(String[] args) {

        // 1. Create a separate connection to verify database state.
        try (Connection verificationConnection =
                     DatabaseConnection.getConnection()) {

            UserRepository verificationRepository =
                    new JdbcUserRepository(verificationConnection);

            User user = verificationRepository.save(new User("First_name", "rollback@test.com", "password"));

            // Replace this with the ID of your test user.
            Long userId = user.getUserId();

            // 2. Check the username before the update.
            User before = verificationRepository.findById(userId)
                    .orElseThrow(() ->
                            new IllegalStateException("User not found"));

            System.out.println("Before update: " + before.getUsername());

            // 3. Attempt the update through your application/service.
            // TODO: Call your existing username update method here.
            // Temporarily force the repository's reload (findById)
            // inside update() to fail, as discussed.

            // 4. Check the database after the failed update.
            User after = verificationRepository.findById(userId)
                    .orElseThrow(() ->
                            new IllegalStateException("User not found"));

            System.out.println("After update: " + after.getUsername());

            // 5. Compare the results.
            if (before.getUsername().equals(after.getUsername())) {
                System.out.println("PASS: Database username was unchanged.");
            } else {
                System.out.println("FAIL: Database username was changed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

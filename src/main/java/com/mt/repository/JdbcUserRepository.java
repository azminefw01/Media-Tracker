package com.mt.repository;

import com.mt.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcUserRepository implements UserRepository {
    private Connection connection;

    public JdbcUserRepository (Connection connection) {
        this.connection = connection;
    }

    @Override
    public User save(User user) {
        String sql = """
                INSERT INTO users (username, email, password_hash, created_at, updated_at) VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement st = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            st.setString(1, user.getUsername());
            st.setString(2, user.getEmail());
            st.setString(3, user.getPasswordHash());

            st.setTimestamp(4, java.sql.Timestamp.valueOf(user.getCreatedAt()));

            if (user.getUpdatedAt() != null) {
                st.setTimestamp(5, java.sql.Timestamp.valueOf(user.getUpdatedAt()));
            } else {
                st.setNull(5, Types.TIMESTAMP);
            }

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("Adding user failed. No rows affected.");
            }

            try (ResultSet generatedKeys = st.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    user.setUserId(generatedKeys.getLong(1));
                } else {
                    throw new RuntimeException("Failed to generate user id.");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to save user " + e.getMessage());
        }

        return user;
    }


    @Override
    public List<User> findAll() {
        String sql = "SELECT * FROM users";

        List<User> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUser(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch all users from database " + e.getMessage());
        }

        return list;
    }

    @Override
    public Optional<User> findById(Long userId) {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToUser(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch user " + userId + " from database " + e.getMessage());
        }
    }

    @Override
    public Optional<User> findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, username);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToUser(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch user " + username + " from database " + e.getMessage());
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT 1 FROM users WHERE email = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, email);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToUser(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch user " + email + " from database " + e.getMessage());
        }
    }



    @Override
    public User update(User user) {

        // 1. Validate the incoming object
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null!");
        }

        if (user.getUserId() == null) {
            throw new IllegalArgumentException("User ID cannot be null!");
        }

        if (user.getUpdatedAt() == null) {
            throw new IllegalArgumentException("Updated timestamp cannot be null!");
        }

        Long userId = user.getUserId();

        String sql = """
            UPDATE users
            SET username = ?,
                email = ?,
                password_hash = ?,
                updated_at = ?
            WHERE user_id = ?
            """;

        // 2. Check the current connection state
        try {
            if (!connection.getAutoCommit()) {
                throw new IllegalStateException(
                        "Connection is already participating in a transaction!"
                );
            }

            // 3. Disable auto-commit
            connection.setAutoCommit(false);

        } catch (SQLException e) {
            closeConnection(e);
            throw new RuntimeException(
                    "Could not start transaction for user " + userId, e
            );
        }

        User updatedUser;

        try {

            // 4. Execute the database update
            try (PreparedStatement st = connection.prepareStatement(sql)) {

                st.setString(1, user.getUsername());
                st.setString(2, user.getEmail());
                st.setString(3, user.getPasswordHash());
                st.setTimestamp(4,
                        java.sql.Timestamp.valueOf(user.getUpdatedAt()));
                st.setLong(5, userId);

                int affectedRows = st.executeUpdate();

                if (affectedRows != 1) {
                    throw new IllegalStateException(
                            "Expected to update exactly one user, but updated "
                                    + affectedRows + " rows. User ID: " + userId
                    );
                }
            }

            // 5. Retrieve the updated record
            updatedUser = findById(userId)
                    .orElseThrow(() -> new IllegalStateException(
                            "User " + userId
                                    + " could not be retrieved after update!"
                    ));

            // 6. Commit the transaction
            connection.commit();

        } catch (SQLException | RuntimeException failure) {

            // Attempt rollback
            boolean rollbackSucceeded = false;

            try {
                connection.rollback();
                rollbackSucceeded = true;

            } catch (SQLException rollbackFailure) {
                failure.addSuppressed(rollbackFailure);
                closeConnection(failure);
            }

            // Restore auto-commit only after successful rollback
            if (rollbackSucceeded) {
                try {
                    connection.setAutoCommit(true);

                } catch (SQLException restoreFailure) {
                    failure.addSuppressed(restoreFailure);
                    closeConnection(failure);
                }
            }

            // Preserve the original failure
            if (failure instanceof SQLException) {
                throw new RuntimeException(
                        "Database error while updating user " + userId,
                        failure
                );
            }

            throw (RuntimeException) failure;
        }

        // 7. Restore auto-commit after successful commit
        // This is deliberately outside the rollback catch.
        try {
            connection.setAutoCommit(true);

        } catch (SQLException restoreFailure) {
            closeConnection(restoreFailure);

            throw new RuntimeException(
                    "User " + userId
                            + " was updated and committed, but auto-commit "
                            + "could not be restored.",
                    restoreFailure
            );
        }

        return updatedUser;
    }



    @Override
    public boolean deleteById(Long userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);

            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete user " + userId + " from database " + e.getMessage());
        }
    }

    @Override
    public boolean deleteByUser(User user) {
        String sql = "DELETE FROM users WHERE user_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, user.getUserId());

            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete user " + user.getUsername() + " from database " + e.getMessage());
        }
    }


    @Override
    public boolean existsById(Long userId) {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return true;
                }

                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException("User with the it " + userId + " doesn't exist " + e.getMessage());
        }
    }

    @Override
    public boolean existsByUsername(String username) {
        String sql = "SELECT 1 FROM users WHERE username = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, username);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }

            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to check username availability " + e.getMessage());
        }
    }

    @Override
    public boolean existsByEmail(String email) {
        String sql = "SELECT 1 FROM users WHERE email = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, email);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }

            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to check email availability " + e.getMessage());
        }
    }


    private User mapRowToUser (ResultSet resultSet) throws SQLException{
        Long userId = resultSet.getLong("user_id");
        String username = resultSet.getString("username");
        String passwordHash = resultSet.getString("password_hash");
        String email = resultSet.getString("email");
        Timestamp createdAt = resultSet.getTimestamp("created_at");
        Timestamp updatedAt = resultSet.getTimestamp("updated_at");

        User user = new User(
          userId,
          username,
          email,
          passwordHash,
          createdAt != null ? createdAt.toLocalDateTime() : null,
          updatedAt != null ? updatedAt.toLocalDateTime() : null
        );

        return user;
    }

    private void closeConnection(Throwable failure) {
        try {
            if (!connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException closeFailure) {
            failure.addSuppressed(closeFailure);
        }
    }
}

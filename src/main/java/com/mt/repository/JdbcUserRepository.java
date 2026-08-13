package com.mt.repository;

import com.mt.model.User;

import java.sql.*;
import java.util.List;

public class JdbcUserRepository implements UserRepository {
    private Connection connection;

    public JdbcUserRepository (Connection connection) {
        this.connection = connection;
    }

    @Override
    public User save(User user) {
        String sql = """
                INSERT INTO users (username, password_hash, email, created_at, updated_at) VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement st = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            st.setString(1, user.getUsername());
            st.setString(2, user.getPassword());
            st.setString(3, user.getEmail());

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
    public User update(User user) {
        return null;
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public User findById(int userId) {
        return null;
    }

    @Override
    public boolean deleteById(int userId) {
        return false;
    }

    @Override
    public boolean deleteByUser(User user) {
        return false;
    }

    @Override
    public boolean existsById(int userId) {
        return false;
    }
}

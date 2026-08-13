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
        String sql = """
                UPDATE users
                username = ?, password_hash = ?, email = ?, updated_at = ? WHERE user_id = ?
                """;

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            st.setString(1, user.getUsername());

            st.setString(2, user.getPassword());

            st.setString(3, user.getEmail());

            st.setTimestamp(4, java.sql.Timestamp.valueOf(user.getUpdatedAt()));

            st.setLong(5, user.getUserId());

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("Updating user " + user.getUserId() + " failed");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update user " + user.getUserId() + " " + e.getMessage());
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
                    list.add(mapRowtoUser(rs));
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
                    return Optional.of(mapRowtoUser(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to fetch user " + userId + " from database " + e.getMessage());
        }
    }

    @Override
    public boolean deleteById(Long userId) {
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

    private User mapRowToUser (ResultSet resultSet) throws SQLException{
        Long userId = resultSet.getLong("user_id");
        String username = resultSet.getString("username");
        String password = resultSet.getString("password_hash");
        String email = resultSet.getString("email");
        Timestamp createdAt = resultSet.getTimestamp("created_at");
        Timestamp updatedAt = resultSet.getTimestamp("updated_at");

        User user = new User(
          userId,
          username,
          password,
          email,
          createdAt != null ? createdAt.toLocalDateTime() : null,
          updatedAt != null ? updatedAt.toLocalDateTime() : null
        );

        return user;
    }
}

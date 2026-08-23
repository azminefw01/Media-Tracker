package com.mt.repository;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.User;
import com.mt.model.UserMedia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcUserMediaRepository implements UserMediaRepository {
    private Connection connection;

    public JdbcUserMediaRepository (Connection connection) {
        this.connection = connection;
    }

    @Override
    public UserMedia save(Long userId, Long mediaId) {
        String sql = """
                INSERT INTO user_medias (user_id, media_id) VALUES (?, ?) 
                """;

        try (PreparedStatement st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            st.setLong(1, userId);

            st.setLong(2, mediaId);

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("No rows affected!");
            }

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    Long userMediaIdValue = rs.getLong(1);

                    return findById(userMediaIdValue)
                            .orElseThrow(() -> new RuntimeException("Unable to save the User Media integration. Failed to get keys!"));
                } else {
                    throw new RuntimeException("Unable to save the User Media integration. Failed to get keys!");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to save User Media! " + e.getMessage());
        }
    }


    @Override
    public Optional<UserMedia> findById(Long userMediaId) {
        String sql = "SELECT * FROM user_medias WHERE user_media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userMediaId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToUserMedia(rs));
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find user-media by id! " + e.getMessage());
        }
    }

    @Override
    public Optional<UserMedia> findById(Long userId, Long mediaId) {
        String sql = "SELECT * FROM user_medias WHERE user_id = ? AND media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);
            st.setLong(2, mediaId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return  Optional.of(mapRowToUserMedia(rs));
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find user-media by the combination of IDs! " + e.getMessage());
        }
    }

    @Override
    public List<UserMedia> findMediaByUser(User user) {
        String sql = "SELECT * FROM user_medias WHERE user_id = ?";
        List<UserMedia> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, user.getUserId());

            try ( ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUserMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integrations!");
        }

        return list;
    }

    @Override
    public List<UserMedia> findAllUserMedia() {
        String sql = "SELECT * FROM user_medias";
        List<UserMedia> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            try (ResultSet rs =st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUserMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integrations!");
        }

        return list;
    }

    @Override
    public List<UserMedia> findUserMediaByStatus(MediaStatus mediaStatus) {
        String sql = "SELECT * FROM user_medias WHERE media_status = ?";
        List<UserMedia> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, mediaStatus.name());

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUserMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integrations by the status " + mediaStatus.toString() + e.getMessage());
        }

        return list;
    }


    @Override
    public UserMedia update(UserMedia userMedia) {
        String sql = """
                UPDATE user_medias
                SET user_id = ?, media_id = ?, media_status = ?, added_at = ?, completed_at = ? WHERE user_media_id = ?
                """;

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userMedia.getUserId());
            st.setLong(2, userMedia.getMediaId());
            st.setString(3, userMedia.getMediaStatus().name());

            st.setTimestamp(4, Timestamp.valueOf(userMedia.getAddedAt()));

            if (userMedia.getCompletedAt() != null) {
                st.setTimestamp(5, Timestamp.valueOf(userMedia.getCompletedAt()));
            } else {
                st.setNull(5, Types.TIMESTAMP);
            }

            st.setLong(6, userMedia.getUserMediaId());

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("No rows affected!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update the User Media integration! " + e.getMessage());
        }

        return userMedia;
    }


    @Override
    public boolean deleteByUserAndMedia(User user, Media media) {
        String sql = "DELETE FROM user_medias WHERE user_id =? AND media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, user.getUserId());
            st.setLong(2, media.getMediaId());

            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete the User Media integration! " + e.getMessage());
        }
    }

    @Override
    public boolean deleteById(Long userMediaId) {
        String sql = "DELETE FROM user_medias WHERE user_media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userMediaId);

            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete the User Media integration! " + e.getMessage());
        }
    }


    @Override
    public boolean existsById(Long userMediaId) {
        String sql = "SELECT 1 FROM user_medias WHERE user_media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userMediaId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return true;
                }

                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integration! " + e.getMessage());
        }
    }

    @Override
    public boolean existsById(Long userId, Long mediaId) {
        String sql = "SELECT 1 FROM user_medias WHERE user_id = ? AND media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);
            st.setLong(2, mediaId);

            try (ResultSet rs = st.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integration! " + e.getMessage());
        }
    }


    private UserMedia mapRowToUserMedia(ResultSet rs) throws SQLException {
        Long userMediaId = rs.getLong("user_media_id");
        Long userId = rs.getLong("user_id");
        Long mediaId = rs.getLong("media_id");
        MediaStatus mediaStatus = MediaStatus.valueOf(rs.getString("media_status"));
        Timestamp addedAt = rs.getTimestamp("added_at");
        Timestamp completedAt = rs.getTimestamp("completed_at");

        UserMedia userMedia = new UserMedia(
          userMediaId,
          userId,
          mediaId,
          mediaStatus,
          addedAt != null ? addedAt.toLocalDateTime() : null,
          completedAt != null ? completedAt.toLocalDateTime() : null
        );

        return userMedia;
    }
}

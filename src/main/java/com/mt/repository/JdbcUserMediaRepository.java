package com.mt.repository;

import com.mt.model.*;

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

        if (userId == null || mediaId == null) {
            throw new IllegalArgumentException(
                    "User ID and Media ID cannot be null!"
            );
        }

        String sql = """
            INSERT INTO user_medias (user_id, media_id)
            VALUES (?, ?)
            """;

        try (PreparedStatement st = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            st.setLong(1, userId);
            st.setLong(2, mediaId);

            int affectedRows = st.executeUpdate();

            if (affectedRows != 1) {
                throw new IllegalStateException(
                        "Expected to insert one UserMedia record, but inserted "
                                + affectedRows
                );
            }

            Long generatedId;

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new IllegalStateException(
                            "UserMedia was inserted, but no generated ID was returned!"
                    );
                }

                generatedId = rs.getLong(1);
            }

            return findById(generatedId)
                    .orElseThrow(() -> new IllegalStateException(
                            "Inserted UserMedia record could not be retrieved!"
                    ));

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to save UserMedia for user ID "
                            + userId + " and media ID " + mediaId,
                    e
            );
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
    public List<UserMedia> findUserMediaByUserIdAndStatus(Long userId, MediaStatus mediaStatus) {
        String sql = "SELECT * FROM user_medias WHERE user_id =? AND media_status = ?";
        List<UserMedia> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);
            st.setString(2, mediaStatus.name());

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUserMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integrations by the status " + mediaStatus.name() + e.getMessage());
        }

        return list;
    }

    @Override
    public List<UserMedia> findUserMediaByUserIdAndMediaType(Long userId, MediaType mediaType) {
        String sql =
                """
                SELECT um.* FROM user_medias AS um
                INNER JOIN medias AS m ON um.media_id = m.media_id
                WHERE user_id = ? AND media_type = ?;
                """;
        List<UserMedia> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);
            st.setString(2, mediaType.name());

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUserMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find the User Media integrations by the type " + mediaType.name() + e.getMessage());
        }

        return list;
    }

    @Override
    public List<UserMedia> searchAndFilterUserMedia(Long userId, String title, MediaType mediaType, MediaStatus mediaStatus) {
        String sql = """
                SELECT um.* FROM user_medias AS um
                INNER JOIN medias AS m ON um.media_id = m.media_id
                WHERE um.user_id = ?
                AND (? IS NULL OR LOWER(m.title) LIKE ?)
                AND (? IS NULL OR m.media_type = ?)
                AND (? IS NULL OR um.media_status = ?);
                """;
        List<UserMedia> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, userId);

            if (title != null) {
                st.setString(2, title.toLowerCase());
            } else {
                st.setNull(2, Types.VARCHAR);
            }

            if (title != null) {
                st.setString(3, "%" + title.toLowerCase() + "%");
            } else {
                st.setNull(3, Types.VARCHAR);
            }

            if (mediaType != null) {
                st.setString(4, mediaType.name());
            } else {
                st.setNull(4, Types.VARCHAR);
            }

            if (mediaType != null) {
                st.setString(5, mediaType.name());
            } else {
                st.setNull(5, Types.VARCHAR);
            }

            if (mediaStatus != null) {
                st.setString(6, mediaStatus.name());
            } else {
                st.setNull(6, Types.VARCHAR);
            }

            if (mediaStatus != null) {
                st.setString(7, mediaStatus.name());
            } else {
                st.setNull(7, Types.VARCHAR);
            }

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToUserMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to retrieve any User Media " + e.getMessage());
        }

        return list;
    }


    @Override
    public UserMedia update(UserMedia userMedia) {

        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException(
                    "UserMedia and its ID cannot be null!"
            );
        }

        if (userMedia.getMediaStatus() == null) {
            throw new IllegalArgumentException(
                    "Media status cannot be null!"
            );
        }

        String sql = """
            UPDATE user_medias
            SET media_status = ?, completed_at = ?
            WHERE user_media_id = ?
            """;

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            st.setString(1, userMedia.getMediaStatus().name());

            if (userMedia.getCompletedAt() != null) {
                st.setTimestamp(2, Timestamp.valueOf(userMedia.getCompletedAt()));
            } else {
                st.setNull(2, Types.TIMESTAMP);
            }

            st.setLong(3, userMedia.getUserMediaId());

            int affectedRows = st.executeUpdate();

            if (affectedRows != 1) {
                throw new IllegalStateException(
                        "Expected to update one UserMedia record, but updated "
                                + affectedRows
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to update UserMedia with ID "
                            + userMedia.getUserMediaId(),
                    e
            );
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

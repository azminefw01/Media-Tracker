package com.mt.repository;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.MediaType;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcMediaRepository implements MediaRepository {

    private Connection connection;
    public JdbcMediaRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Media save(Media media) {
        String sql = """
                INSERT INTO medias (title, media_type, inserted_at) VALUES (?, ?, ?)
                """;

        try (PreparedStatement st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            st.setString(1, media.getTitle());

            st.setString(2, media.getMediaType().name());

            st.setTimestamp(3, java.sql.Timestamp.valueOf(media.getInsertedAt()));

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("No rows were affected!");
            }

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    media.setMediaId(rs.getLong(1));
                } else {
                    throw new SQLException("Unable to get media ID. Task save failed.");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to save media! " + e.getMessage());
        }

        return media;
    }


    @Override
    public Optional<Media> findById(long mediaId) {
        String sql = "SELECT * FROM medias WHERE media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, mediaId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToMedia(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by id! " + e.getMessage());
        }
    }

    @Override
    public List<Media> findAll() {
        String sql = "SELECT * FROM medias";
        ArrayList<Media> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToMedia(rs));
                }
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find medias! " + e.getMessage());
        }
    }

    @Override
    public List<Media> findByMediaType(MediaType mediaType) {
        String sql = "SELECT * FROM medias WHERE media_type = ?";
        ArrayList<Media> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, mediaType.name());

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToMedia(rs));
                }
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find medias by media type! " + e.getMessage());
        }
    }

    @Override
    public List<Media> findByTitle(String title) {
        String sql = "SELECT * FROM medias WHERE title LIKE ?";

        List<Media> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, title.toLowerCase());

            try (ResultSet rs = st.executeQuery()) {
                while(rs.next()) {
                    list.add(mapRowToMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find medias by title! " + e.getMessage());
        }

        return list;
    }

    @Override
    public List<Media> findByTitleAndMediaType(String title, MediaType mediaType) {
        String sql = "SELECT * FROM medias WHERE title LIKE ? AND media_type = ?";

        List<Media> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, title.toLowerCase());
            st.setString(2, mediaType.name());

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToMedia(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find medias by title and media type! " + e.getMessage());
        }

        return list;
    }


    @Override
    public Media update(Media media) {
        String sql = """
                UPDATE medias
                SET title = ?, media_type = ?, inserted_at = ? WHERE media_id = ?
                """;

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            st.setString(1, media.getTitle());

            st.setString(2, media.getMediaType().name());

            st.setTimestamp(3, Timestamp.valueOf(media.getInsertedAt()));

            st.setLong(4, media.getMediaId());

            int affectedRow = st.executeUpdate();

            if (affectedRow == 0) {
                throw new RuntimeException("No rows were affected!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update media! " + e.getMessage());
        }

        return media;
    }


    @Override
    public boolean deleteById(long mediaId) {
        String sql = "DELETE FROM medias WHERE media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            st.setLong(1, mediaId);
            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete media by id! " + e.getMessage());
        }
    }

    @Override
    public boolean deleteByMedia(Media media) {
        String sql = "DELETE FROM medias WHERE media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, media.getMediaId());

            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete media! " + e.getMessage());
        }
    }


    @Override
    public boolean existsById(long mediaId) {
        String sql = "SELECT 1 FROM medias WHERE media_id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, mediaId);

            try (ResultSet rs = st.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by id! " + e.getMessage());
        }
    }

    @Override
    public boolean existsByTitle(String title) {
        String sql = "SELECT 1 FROM medias WHERE title = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, title.toLowerCase());

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }

            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by title! " + e.getMessage());
        }
    }

    @Override
    public boolean existsByMediaType(MediaType mediaType) {
        String sql = "SELECT 1 FROM medias WHERE media_type = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, mediaType.name());

            try (ResultSet rs = st.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by media type! " + e.getMessage());
        }
    }

    @Override
    public boolean existsByTitleAndMediaType(String title, MediaType mediaType) {
        String sql = "SELECT 1 FROM medias WHERE title = ? AND media_type = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, title.toLowerCase());
            st.setString(2,mediaType.name());

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return  true;
                }
            }

            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by title and media type! " + e.getMessage());
        }
    }


    private Media mapRowToMedia(ResultSet rs) throws SQLException {
        Long mediaId = rs.getLong("media_id");
        String title = rs.getString("title");
        MediaType mediaType = MediaType.valueOf(rs.getString("media_type"));
        Timestamp insertedAt = rs.getTimestamp("inserted_at");

//        Long userIdValue = rs.getLong("user_id");
//        Long userId = rs.wasNull() ? null : userIdValue;

//        MediaStatus mediaStatus = MediaStatus.valueOf(rs.getString("media_status"));

//        Timestamp completedAt = rs.getTimestamp("completed_at");

        Media media = new Media (
                mediaId,
                title,
                mediaType,
                insertedAt != null ? insertedAt.toLocalDateTime() : null
        );

//        Long userIdValue = rs.getLong("user_id");
//        if (!rs.wasNull()) {
//            media.setUserId(userIdValue);
//        }

        return media;
    }


    //    @Override
//    public List<Media> findByStatus(MediaStatus mediaStatus) {
//        String sql = "SELECT * FROM medias WHERE media_status = ?";
//        ArrayList<Media> list = new ArrayList<>();
//
//        try (PreparedStatement st = connection.prepareStatement(sql)) {
//            st.setString(1, mediaStatus.name());
//
//            try (ResultSet rs = st.executeQuery()) {
//                while (rs.next()) {
//                    list.add(mapRowtoMedia(rs));
//                }
//            }
//
//            return list;
//
//        } catch (SQLException e) {
//            throw new RuntimeException("Unable to find medias by media status! " + e.getMessage());
//        }
//    }

    //    @Override
//    public List<Media> findMediaByUser(Long userId) {
//        String sql = "SELECT * FROM medias WHERE user_id = ?";
//        List<Media> list = new ArrayList<>();
//
//        try (PreparedStatement st = connection.prepareStatement(sql)) {
//            if (userId != null) {
//                st.setLong(1, userId);
//            } else {
//                throw new IllegalArgumentException("User id is null!");
//            }
//
//            try (ResultSet rs = st.executeQuery()) {
//                while(rs.next()) {
//                    list.add(mapRowtoMedia(rs));
//                }
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException("Unable to find medias by user! " + e.getMessage());
//        }
//
//        return list;
//    }

//    public List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus) {
//        String sql = "SELECT * FROM medias WHERE media_type = ? AND media_status = ?";
//        List<Media> list = new ArrayList<>();
//
//        try (PreparedStatement st = connection.prepareStatement(sql)) {
//            st.setString(1, mediaType.name());
//            st.setString(2, mediaStatus.name());
//
//            try (ResultSet rs = st.executeQuery()) {
//                while(rs.next()) {
//                    list.add(mapRowtoMedia(rs));
//                }
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Unable to find medias by type and status! " + e.getMessage());
//        }
//
//        return list;
//    }

}

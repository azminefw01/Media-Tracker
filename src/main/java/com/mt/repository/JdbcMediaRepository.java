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
                INSERT INTO medias (title, media_type, media_status, added_at, completed_at) VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            st.setString(1, media.getTitle());

            st.setString(2, media.getMediaType().name());

            st.setString(3, media.getStatus().name());

            //st.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            st.setTimestamp(4, Timestamp.valueOf(media.getAddedAt()));

            if (media.getCompletedAt() != null) {
                st.setTimestamp(5, Timestamp.valueOf(media.getCompletedAt()));
            } else {
                st.setNull(5, java.sql.Types.TIMESTAMP);
            }

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Failed to add media. No rows affected.");
            }

            try (ResultSet generatedKeys = st.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    media.setMediaId(generatedKeys.getLong(1));
                } else {
                    throw new SQLException("Failed to add media. No Media Id obtained");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to save media! " + e.getMessage());
        }

        return media;
    }

    @Override
    public Optional<Media> findById(long mediaId) {
        String sql = "SELECT * FROM medias WHERE id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, mediaId);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowtoMedia(rs));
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
                    list.add(mapRowtoMedia(rs));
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
                    list.add(mapRowtoMedia(rs));
                }
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find medias by media type! " + e.getMessage());
        }
    }

    @Override
    public List<Media> findByStatus(MediaStatus mediaStatus) {
        String sql = "SELECT * FROM medias WHERE media_status = ?";
        ArrayList<Media> list = new ArrayList<>();

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, mediaStatus.name());

            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowtoMedia(rs));
                }
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find medias by media status! " + e.getMessage());
        }
    }

    @Override
    public Media update(Media media) {
        String sql = """
                UPDATE medias
                title = ?, media_type = ?, media_status = ?, added_at = ?, completed_at = ? where id =?
                """;

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, media.getTitle());
            st.setString(2, media.getMediaType().name());
            st.setString(3, media.getStatus().name());
            st.setTimestamp(4, Timestamp.valueOf(media.getAddedAt()));

            if (media.getCompletedAt() != null) {
                st.setTimestamp(5, Timestamp.valueOf(media.getCompletedAt()));
            } else {
                st.setNull(5, java.sql.Types.TIMESTAMP);
            }

            st.setLong(6, media.getMediaId());

            int affectedRows = st.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Failed to update media. No rows affected.");
            }

            return media;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update media! " + e.getMessage());
        }
    }

    @Override
    public boolean deleteById(long id) {
        String sql = "DELETE FROM medias WHERE id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {

            st.setLong(1, id);
            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete media by id! " + e.getMessage());
        }
    }

    @Override
    public boolean deleteByMedia(Media media) {
        String sql = "DELETE FROM medias WHERE id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, media.getMediaId());

            return st.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete media! " + e.getMessage());
        }
    }

    @Override
    public boolean existsById(long id) {
        String sql = "SELECT * FROM medias WHERE id = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setLong(1, id);

            try (ResultSet rs = st.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by id! " + e.getMessage());
        }
    }

    @Override
    public boolean existsByMediaType(MediaType mediaType) {
        String sql = "SELECT * FROM medias WHERE media_type = ?";

        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, mediaType.name());

            try (ResultSet rs = st.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to find media by media type! " + e.getMessage());
        }
    }



    private Media mapRowtoMedia(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String title = rs.getString("title");
        MediaType mediaType = MediaType.valueOf(rs.getString("media_type"));
        MediaStatus mediaStatus = MediaStatus.valueOf(rs.getString("media_status"));
        Timestamp addedAt = rs.getTimestamp("added_at");
        Timestamp completedAt = rs.getTimestamp("completed_at");

        Media media = new Media (
                id,
                title,
                mediaType,
                addedAt != null ? addedAt.toLocalDateTime() : null,
                completedAt != null ? completedAt.toLocalDateTime() : null,
                mediaStatus
        );

        return media;
    }
}

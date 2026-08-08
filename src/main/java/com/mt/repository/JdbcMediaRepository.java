package com.mt.repository;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.MediaType;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class JdbcMediaRepository implements MediaRepository {
    private Connection connection;
    public JdbcMediaRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Media save(Media media) {
        return null;
    }

    @Override
    public Optional<Media> findById(long id) {
        return Optional.empty();
    }

    @Override
    public List<Media> findAll() {
        return List.of();
    }

    @Override
    public List<Media> findByMediaType(MediaType mediaType) {
        return List.of();
    }

    @Override
    public List<Media> findByStatus(MediaStatus mediaStatus) {
        return List.of();
    }

    @Override
    public Media update(Media media) {
        return null;
    }

    @Override
    public boolean delete(long id) {
        return false;
    }

    @Override
    public boolean delete(Media media) {
        return false;
    }

    @Override
    public boolean existsById(long id) {
        return false;
    }

    @Override
    public boolean existsByMediaType(MediaType mediaType) {
        return false;
    }
}

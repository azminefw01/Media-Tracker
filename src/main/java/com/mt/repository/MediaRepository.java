package com.mt.repository;

import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.MediaStatus;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface MediaRepository {

    // C

    Media save(Media media);


    // R

    Optional<Media> findById(long id);

    List<Media> findAll();

    List<Media> findByMediaType(MediaType mediaType);


    // U

    Media update(Media media);


    // D

    boolean deleteById(long id);

    boolean deleteByMedia(Media media);


    // Helper methods

    boolean existsById(long id);

    boolean existsByMediaType(MediaType mediaType);


    //List<Media> findMediaByUser(Long userId);

    //List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus);

    //List<Media> findByStatus(MediaStatus mediaStatus);
}

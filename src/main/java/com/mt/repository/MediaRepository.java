package com.mt.repository;

import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.MediaStatus;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface MediaRepository {

    Media save(Media media);

    Optional<Media> findById(long id);

    List<Media> findAll();

    List<Media> findByMediaType(MediaType mediaType);

    //List<Media> findByStatus(MediaStatus mediaStatus);

    Media update(Media media);

    boolean deleteById(long id);

    boolean deleteByMedia(Media media);

    boolean existsById(long id);

    boolean existsByMediaType(MediaType mediaType);

    //List<Media> findMediaByUser(Long userId);

    //List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus);
}

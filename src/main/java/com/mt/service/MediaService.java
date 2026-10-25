package com.mt.service;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.MediaType;

import java.util.List;
import java.util.Optional;


public interface MediaService {

    // C

    Media createMedia(String title, MediaType mediaType);


    // R

    Optional<Media> findMediaById (Long Id);

    List<Media> findAllMedia();

    List<Media> findAllMediaByMediaType(MediaType mediaType);


    // U

    Media updateMedia(Media media);


    // D

    boolean deleteMediaById (Long Id);

    boolean deleteMediaByMedia(Media media);


    // Action methods

    Media changeTitle(Media media, String newTitle);

    Media changeMediaType(Media media, MediaType newMediaType);

    List<Media> searchMediaByTitle(String title);

    List<Media> searchMediaByTitleAndMediaType(String title, MediaType mediaType);


    //List<Media> findAllByMediaStatus(MediaStatus mediaStatus);

    //List<Media> findAllMediaByUser(Long userId);

    //List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus);
}

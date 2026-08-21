package com.mt.service;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.MediaType;

import java.util.List;
import java.util.Optional;


public interface MediaService {

    Media createMedia(String title, MediaType mediaType);

    Optional<Media> findMediaById (Long Id);

    List<Media> findAllMedia();

    List<Media> findAllMediaByMediaType(MediaType mediaType);

    boolean deleteMediaById (Long Id);

    boolean deleteByMedia(Media media);

    Media updateMedia(Media media);

    //List<Media> findAllByMediaStatus(MediaStatus mediaStatus);

    //List<Media> findAllMediaByUser(Long userId);

    //List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus);

    Media changeTitle(Media media, String newTitle);

    Media changeType(Media media, MediaType newMediaType);
}

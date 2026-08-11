package com.mt.service;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.MediaType;

import java.util.List;


public interface MediaService {

    Media createMedia(String title, MediaType mediaType);

    Media findMediaById (long Id);

    List<Media> findAllMedia();

    List<Media> findAllMediaByMediaType(MediaType mediaType);

    boolean deleteMediaById (long Id);

    boolean deleteByMedia(Media media);

    Media updateMedia(Media media);
}

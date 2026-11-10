package com.mt.controller;

import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.service.MediaService;

import java.util.List;
import java.util.Optional;

public class MediaController {
    private final MediaService mediaService;

    public MediaController(MediaService mediaService) {
        this.mediaService = mediaService;
    }

    public Media createMedia(String title, MediaType mediaType) {
        return mediaService.createMedia(title, mediaType);
    }

    public List<Media> getAllMedia() {
        return mediaService.findAllMedia();
    }

    public Optional<Media> findMediaById(Long mediaId) {
        return mediaService.findMediaById(mediaId);
    }

    public List<Media> findMediaByMediaType (MediaType mediaType) {
        return mediaService.findAllMediaByMediaType(mediaType);
    }

    public List<Media> searchMediaByTitle(String title) {
        return mediaService.searchMediaByTitle(title);
    }

    public List<Media> searchMediaByTitleAndMediaType(String title, MediaType mediaType) {
        return mediaService.searchMediaByTitleAndMediaType(title, mediaType);
    }


}

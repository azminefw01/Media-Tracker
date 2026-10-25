package com.mt.controller;

import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.MediaStatus;
import com.mt.service.MediaService;
import com.mt.service.MediaServiceLogic;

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

    public List<Media> findMediabyMediaType (MediaType mediaType) {
        return mediaService.findAllMediaByMediaType(mediaType);
    }

    public boolean deleteMediaById(Long mediaId) {
        return mediaService.deleteMediaById(mediaId);
    }

//    public List<Media> findAllByMediaStatus(MediaStatus mediaStatus) {
//        return mediaServiceLogic.findAllByMediaStatus(mediaStatus);
//    }

    public Media updateMedia(Media media) {
        return mediaService.updateMedia(media);
    }

    public boolean deletebvMedia(Media media) {
        return mediaService.deleteMediaByMedia(media);
    }

    public List<Media> searchMediaByTitle(String title) {
        return mediaService.searchMediaByTitle(title);
    }

    public List<Media> searchMediaByTitleAndMediaType(String title, MediaType mediaType) {
        return mediaService.searchMediaByTitleAndMediaType(title, mediaType);
    }

//    public List<Media> findAllMediaByUser(Long userId) {
//        return mediaServiceLogic.findAllMediaByUser(userId);
//    }

//    public List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus) {
//        return mediaServiceLogic.findMediaByTypeAndStatus(mediaType, mediaStatus);
//    }
}

package com.mt.controller;

import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.MediaStatus;
import com.mt.service.MediaServiceLogic;

import java.util.List;
import java.util.Optional;

public class MediaController {
    private final MediaServiceLogic mediaServiceLogic;

    public MediaController(MediaServiceLogic mediaServiceLogic) {
        this.mediaServiceLogic = mediaServiceLogic;
    }

    public Media createMedia(String title, MediaType mediaType) {
        return mediaServiceLogic.createMedia(title, mediaType);
    }

    public List<Media> getAllMedia() {
        return mediaServiceLogic.findAllMedia();
    }

    public Optional<Media> findMediaById(Long mediaId) {
        return mediaServiceLogic.findMediaById(mediaId);
    }

    public List<Media> findMediabyMediaType (MediaType mediaType) {
        return mediaServiceLogic.findAllMediaByMediaType(mediaType);
    }

    public boolean deleteMediaById(Long mediaId) {
        return mediaServiceLogic.deleteMediaById(mediaId);
    }

//    public List<Media> findAllByMediaStatus(MediaStatus mediaStatus) {
//        return mediaServiceLogic.findAllByMediaStatus(mediaStatus);
//    }

    public Media updateMedia(Media media) {
        return mediaServiceLogic.updateMedia(media);
    }

    public boolean deletebvMedia(Media media) {
        return mediaServiceLogic.deleteByMedia(media);
    }

//    public List<Media> findAllMediaByUser(Long userId) {
//        return mediaServiceLogic.findAllMediaByUser(userId);
//    }

//    public List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus) {
//        return mediaServiceLogic.findMediaByTypeAndStatus(mediaType, mediaStatus);
//    }
}

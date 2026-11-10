package com.mt.controller;

import com.mt.model.*;
import com.mt.service.UserMediaService;

import java.util.List;
import java.util.Optional;

public class UserMediaController {
    private UserMediaService userMediaService;

    public UserMediaController (UserMediaService userMediaService) {
        this.userMediaService = userMediaService;
    }

    public UserMedia createUserMedia(Media media) {
        return userMediaService.createUserMedia(media);
    };

    public Optional<UserMedia> findById(Long userMediaId) {
        return userMediaService.findUserMediaById(userMediaId);
    };

    public Optional<UserMedia> findById(Long userId, Long mediaId) {
        return userMediaService.findUserMediaById(userId, mediaId);
    };

    public List<UserMedia> findAllUserMedia() {
        return userMediaService.findAllUserMedia();
    };

    public List<UserMedia> findAllUserMediaByUser(User user) {
        return userMediaService.findAllUserMediaByUser(user);
    };

    public boolean deleteUserMedia(Long userMediaId) {
        return userMediaService.deleteUserMedia(userMediaId);
    };

    public boolean deleteUserMedia(User user, Media media) {
        return userMediaService.deleteUserMedia(user, media);
    };

    public boolean existsById(Long userId, Long mediaId) {
        return userMediaService.existsById(userId, mediaId);
    };

    public boolean existsById(Long userMediaId) {
        return userMediaService.existsById(userMediaId);
    };

    public List<UserMedia> filterCurrentUserMediaByMediaStatus(MediaStatus mediaStatus) {
        return userMediaService.filterCurrentUserMediaByStatus(mediaStatus);
    }

    public List<UserMedia> filterCurrentUserMediaByMediaType(MediaType mediaType) {
        return userMediaService.filterCurrentUserMediaByMediaType(mediaType);
    }

    public List<UserMedia> searchAndFilterUserMedia(String title, MediaType mediaType, MediaStatus mediaStatus) {
        return userMediaService.searchAndFilterUserMedia(title, mediaType, mediaStatus);
    }

    public UserMedia startMedia(UserMedia userMedia) {
        return userMediaService.startMedia(userMedia);
    }

    public UserMedia pauseMedia(UserMedia userMedia) {
        return userMediaService.pauseMedia(userMedia);
    }

    public UserMedia dropMedia(UserMedia userMedia) {
        return userMediaService.dropMedia(userMedia);
    }

    public UserMedia resumeMedia(UserMedia userMedia) {
        return userMediaService.resumeMedia(userMedia);
    }

    public UserMedia completeMedia(UserMedia userMedia) {
        return userMediaService.completeMedia(userMedia);
    }

    public UserMedia replayMedia(UserMedia userMedia) {
        return userMediaService.replayMedia(userMedia);
    }

    public UserMedia backlogMedia(UserMedia userMedia) {
        return userMediaService.backlogMedia(userMedia);
    }

}

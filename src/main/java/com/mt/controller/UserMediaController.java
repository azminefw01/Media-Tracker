package com.mt.controller;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.User;
import com.mt.model.UserMedia;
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

    public UserMedia updateUserMedia(UserMedia userMedia) {
        return userMediaService.updateUserMedia(userMedia);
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

//    public UserMedia startMedia(Long userMediaId) {
//        return userMediaService.startMedia(userMediaId);
//    };
//
//    public UserMedia pauseMedia(Long userMediaId) {
//        return userMediaService.pauseMedia(userMediaId);
//    };
//
//    public UserMedia dropMedia(Long userMediaId) {
//        return userMediaService.dropMedia(userMediaId);
//    };
//
//    public UserMedia resumeMedia(Long userMediaId) {
//        return userMediaService.resumeMedia(userMediaId);
//    };
//
//    public UserMedia completeMedia(Long userMediaId) {
//        return userMediaService.completeMedia(userMediaId);
//    };
//
//    public UserMedia replayMedia(Long userMediaId) {
//        return userMediaService.replayMedia(userMediaId);
//    };
//
//    public UserMedia backlogMedia(Long userMediaId) {
//        return userMediaService.backlogMedia(userMediaId);
//    };
}

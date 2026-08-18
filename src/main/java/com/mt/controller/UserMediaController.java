package com.mt.controller;

import com.mt.model.Media;
import com.mt.model.User;
import com.mt.model.UserMedia;
import com.mt.service.UserMediaServiceLogic;

import java.util.List;
import java.util.Optional;

public class UserMediaController {
    private UserMediaServiceLogic userMediaServiceLogic;

    public UserMediaController (UserMediaServiceLogic userMediaServiceLogic) {
        this.userMediaServiceLogic = userMediaServiceLogic;
    }

    public UserMedia createUserMedia(UserMedia userMedia) {
        return userMediaServiceLogic.createUserMedia(userMedia);
    };

    public UserMedia updateUserMedia(UserMedia userMedia) {
        return userMediaServiceLogic.updateUserMedia(userMedia);
    };

    public Optional<UserMedia> findById(Long userMediaId) {
        return userMediaServiceLogic.findById(userMediaId);
    };

    public Optional<UserMedia> findById(Long userId, Long mediaId) {
        return userMediaServiceLogic.findById(userId, mediaId);
    };

    public List<UserMedia> findAllUserMedia() {
        return userMediaServiceLogic.findAllUserMedia();
    };

    public List<UserMedia> findAllUserMediaByUser(User user) {
        return userMediaServiceLogic.findAllUserMediaByUser(user);
    };

    public boolean deleteUserMedia(Long userMediaId) {
        return userMediaServiceLogic.deleteUserMedia(userMediaId);
    };

    public boolean deleteUserMedia(User user, Media media) {
        return userMediaServiceLogic.deleteUserMedia(user, media);
    };

    public boolean existsById(Long userId, Long mediaId) {
        return userMediaServiceLogic.existsById(userId, mediaId);
    };

    public boolean existsById(Long userMediaId) {
        return userMediaServiceLogic.existsById(userMediaId);
    };
}

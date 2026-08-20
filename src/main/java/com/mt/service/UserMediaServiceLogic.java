package com.mt.service;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.User;
import com.mt.model.UserMedia;
import com.mt.repository.JdbcUserMediaRepository;
import com.mt.repository.UserMediaRepository;

import java.util.List;
import java.util.Optional;

public class UserMediaServiceLogic implements UserMediaService {
    private UserMediaRepository userMediaRepository;

    public UserMediaServiceLogic(UserMediaRepository userMediaRepository) {
        this.userMediaRepository = userMediaRepository;
    }

    @Override
    public UserMedia createUserMedia(UserMedia userMedia) {
        if (userMediaRepository.existsById(userMedia.getUserId(), userMedia.getMediaId())) {
            throw new IllegalArgumentException("The Media is already in the User's library");
        } else if (userMedia.getUserId() == null || userMedia.getMediaId() == null) {
            throw new IllegalArgumentException("Media Id and User id can't be null!");
        } else {
            return userMediaRepository.save(userMedia.getUserId(), userMedia.getMediaId());
        }
    }

    @Override
    public UserMedia updateUserMedia(UserMedia userMedia) {
        if (userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        } else {
            return userMediaRepository.update(userMedia);
        }
    }

    @Override
    public Optional<UserMedia> findById(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        return userMediaRepository.findById(userMediaId);
    }

    @Override
    public Optional<UserMedia> findById(Long userId, Long mediaId) {
        if (userId == null || mediaId == null) {
            throw new IllegalArgumentException("User Id or Media Id can't be null!");
        }

        return userMediaRepository.findById(userId, mediaId);
    }

    @Override
    public List<UserMedia> findAllUserMedia() {
        return userMediaRepository.findAllUserMedia();
    }

    @Override
    public List<UserMedia> findAllUserMediaByUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User can't be null!");
        }

        return userMediaRepository.findMediaByUser(user);
    }

    @Override
    public boolean deleteUserMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        return userMediaRepository.deleteById(userMediaId);
    }

    @Override
    public boolean deleteUserMedia(User user, Media media) {
        if (user == null || media == null) {
            throw new IllegalArgumentException("User and Media can't be null!");
        }

        return userMediaRepository.deleteByUserAndMedia(user, media);
    }

    @Override
    public boolean existsById(Long userId, Long mediaId) {
        if (userId == null || mediaId == null) {
            throw new IllegalArgumentException("User Id or Media Id can't be null!");
        }

        return userMediaRepository.existsById(userId, mediaId);
    }

    @Override
    public boolean existsById(Long userMediaId) {
        if  (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        return userMediaRepository.existsById(userMediaId);
    }

    @Override
    public UserMedia startMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.startMedia();

        return userMediaRepository.update(userMedia);
    }

    @Override
    public UserMedia pauseMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.pauseMedia();

        return userMediaRepository.update(userMedia);
    }

    @Override
    public UserMedia dropMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.dropMedia();

        return userMediaRepository.update(userMedia);
    }

    @Override
    public UserMedia resumeMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.resumeMedia();

        return userMediaRepository.update(userMedia);
    }

    @Override
    public UserMedia completeMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.completeMedia();

        return userMediaRepository.update(userMedia);
    }

    @Override
    public UserMedia replayMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.replayMedia();

        return userMediaRepository.update(userMedia);
    }

    @Override
    public UserMedia backlogMedia(Long userMediaId) {
        UserMedia userMedia = userMediaRepository.findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media Id can't be null!"));

        userMedia.backlogMedia();

        return userMediaRepository.update(userMedia);
    }
}

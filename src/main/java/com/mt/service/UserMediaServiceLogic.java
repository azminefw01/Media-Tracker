package com.mt.service;

import com.mt.model.Media;
import com.mt.model.User;
import com.mt.model.UserMedia;
import com.mt.repository.JdbcUserMediaRepository;

import java.util.List;
import java.util.Optional;

public class UserMediaServiceLogic implements UserMediaService {
    private JdbcUserMediaRepository userMediaRepository;

    public UserMediaServiceLogic(JdbcUserMediaRepository userMediaRepository) {
        this.userMediaRepository = userMediaRepository;
    }

    @Override
    public UserMedia createUserMedia(UserMedia userMedia) {
        if (userMedia.getUserId() == null || userMedia.getMediaId() == null) {
            throw new RuntimeException("Media Id and User id can't be null!");
        } else {
            return userMediaRepository.save(userMedia.getUserId(), userMedia.getUserMediaId());
        }
    }

    @Override
    public UserMedia updateUserMedia(UserMedia userMedia) {
        if (userMedia.getUserMediaId() == null) {
            throw new RuntimeException("User-Media Id can't be null!");
        } else {
            return userMediaRepository.update(userMedia);
        }
    }

    @Override
    public Optional<UserMedia> findById(Long userMediaId) {
        return userMediaRepository.findById(userMediaId);
    }

    @Override
    public Optional<UserMedia> findById(Long userId, Long mediaId) {
        return userMediaRepository.findById(userId, mediaId);
    }

    @Override
    public List<UserMedia> findAllUserMedia() {
        return userMediaRepository.findAllUserMedia();
    }

    @Override
    public List<UserMedia> findAllUserMediaByUser(User user) {
        return userMediaRepository.findMediaByUser(user);
    }

    @Override
    public boolean deleteUserMedia(Long userMediaId) {
        return userMediaRepository.deleteById(userMediaId);
    }

    @Override
    public boolean deleteUserMedia(User user, Media media) {
        return userMediaRepository.deleteByUserAndMedia(user, media);
    }

    @Override
    public boolean existsById(Long userId, Long mediaId) {
        return userMediaRepository.existsById(userId, mediaId);
    }

    @Override
    public boolean existsById(Long userMediaId) {
        return userMediaRepository.existsById(userMediaId);
    }
}

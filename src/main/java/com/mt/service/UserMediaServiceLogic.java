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
        if (userMedia == null) {
            throw new IllegalArgumentException("UserMedia must not be null");
        }

        if (userMedia.getUserId() == null || userMedia.getMediaId() == null) {
            throw new IllegalArgumentException("Media Id and User id can't be null!");
        }

        if (userMediaRepository.existsById(userMedia.getUserId(), userMedia.getMediaId())) {
            throw new IllegalArgumentException("The Media is already in the User's library!");
        }

        return userMediaRepository.save(userMedia.getUserId(), userMedia.getMediaId());

    }


    @Override
    public Optional<UserMedia> findUserMediaById(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        return userMediaRepository.findById(userMediaId);
    }

    @Override
    public Optional<UserMedia> findUserMediaById(Long userId, Long mediaId) {
        if (userId == null || mediaId == null) {
            throw new IllegalArgumentException("User Id or Media Id can't be null!");
        }

        return userMediaRepository.findById(userId, mediaId);
    }

    @Override
    public List<UserMedia> findAllUserMedia() {
        List<UserMedia> userMediaList = userMediaRepository.findAllUserMedia();

        if (userMediaList.isEmpty()) {
            throw new IllegalArgumentException("This User has no media in their library!");
        }

        return userMediaList;
    }

    @Override
    public List<UserMedia> findAllUserMediaByUser(User user) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("User can't be null!");
        }

        List<UserMedia> userMediaList = userMediaRepository.findMediaByUser(user);

        if (userMediaList.isEmpty()) {
            throw new IllegalArgumentException("This User has no media in their library!");
        }

        return userMediaList;
    }


    @Override
    public UserMedia updateUserMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
            throw new IllegalArgumentException("The User-Media Id does not exist!");
        }

        return userMediaRepository.update(userMedia);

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
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        return userMediaRepository.existsById(userMediaId);
    }


    @Override
    public UserMedia startMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        userMedia.startMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia pauseMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        userMedia.pauseMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia dropMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        userMedia.dropMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia resumeMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        userMedia.resumeMedia();

        return updateUserMedia(userMedia);
    }

    public UserMedia completeMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media doesn't exist!");
        }

//        if (!existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("User-Media doesn't exist!");
//        }

        userMedia.completeMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia replayMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        userMedia.replayMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia backlogMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        userMedia.backlogMedia();

        return updateUserMedia(userMedia);
    }


    @Override
    public UserMedia startMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));

        userMedia.startMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia pauseMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));

        userMedia.pauseMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia dropMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));

        userMedia.dropMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia resumeMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));

        userMedia.resumeMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia completeMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));

        userMedia.completeMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia replayMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media does not exist!"));

        userMedia.replayMedia();

        return updateUserMedia(userMedia);
    }

    @Override
    public UserMedia backlogMedia(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        UserMedia userMedia = findUserMediaById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException("User-Media does not exist!"));

        userMedia.backlogMedia();

        return updateUserMedia(userMedia);
    }
}

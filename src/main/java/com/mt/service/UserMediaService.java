package com.mt.service;

import com.mt.model.*;

import java.util.List;
import java.util.Optional;

public interface UserMediaService {

    // C

    // UserMedia createUserMedia(UserMedia userMedia);

    UserMedia createUserMedia(Media media);


    // R

    Optional<UserMedia> findUserMediaById(Long userMediaId);

    Optional<UserMedia> findUserMediaById(Long userId, Long mediaId);

    List<UserMedia> findAllUserMedia();

    List<UserMedia> findAllUserMediaByUser(User user);


    // U

    UserMedia updateUserMedia(UserMedia userMedia);


    // D

    boolean deleteUserMedia(Long userMediaId);

    boolean deleteUserMedia(User user, Media media);


    // Helper methods

    boolean existsById(Long userId, Long mediaId);

    boolean existsById(Long userMediaId);

    List<UserMedia> filterCurrentUserMediaByStatus(MediaStatus mediaStatus);

    List<UserMedia> filterCurrentUserMediaByMediaType(MediaType mediaType);

    List<UserMedia> searchAndFilterUserMedia(
            String title,
            MediaType mediaType,
            MediaStatus mediaStatus
    );


    // Action methods

    UserMedia startMedia(UserMedia userMedia);

    UserMedia pauseMedia(UserMedia userMedia);

    UserMedia dropMedia(UserMedia userMedia);

    UserMedia resumeMedia(UserMedia userMedia);

    UserMedia completeMedia(UserMedia userMedia);

    UserMedia replayMedia(UserMedia userMedia);

    UserMedia backlogMedia(UserMedia userMedia);


//    UserMedia startMedia(Long userMediaId);
//
//    UserMedia pauseMedia(Long userMediaId);
//
//    UserMedia dropMedia(Long userMediaId);
//
//    UserMedia resumeMedia(Long userMediaId);
//
//    UserMedia completeMedia(Long userMediaId);
//
//    UserMedia replayMedia(Long userMediaId);
//
//    UserMedia backlogMedia(Long userMediaId);
}

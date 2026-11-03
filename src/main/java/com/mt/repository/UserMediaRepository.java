package com.mt.repository;

import com.mt.model.*;

import java.util.List;
import java.util.Optional;

public interface UserMediaRepository {

    // C

    UserMedia save (Long userId, Long mediaId);


    // R

    Optional<UserMedia> findById(Long userMediaId);

    Optional<UserMedia> findById(Long userId, Long mediaId);

    List<UserMedia> findMediaByUser(User user);

    List<UserMedia> findAllUserMedia();

    List<UserMedia> findUserMediaByUserIdAndStatus(Long userId, MediaStatus mediaStatus);

    List<UserMedia> findUserMediaByUserIdAndMediaType(Long userId, MediaType mediaType);

    List<UserMedia> searchAndFilterUserMedia(
            Long userId,
            String title,
            MediaType mediaType,
            MediaStatus mediaStatus
    );


    // U

    UserMedia update(UserMedia userMedia);


    // D

    boolean deleteByUserAndMedia(User user, Media media);

    boolean deleteById(Long userMediaId);


    // Helper methods

    boolean existsById(Long userMediaId);

    boolean existsById(Long userId, Long mediaId);
}

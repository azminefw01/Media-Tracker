package com.mt.repository;

import com.mt.model.Media;
import com.mt.model.MediaStatus;
import com.mt.model.User;
import com.mt.model.UserMedia;

import java.util.List;
import java.util.Optional;

public interface UserMediaRepository {

    UserMedia save (Long userId, Long mediaId);

    Optional<UserMedia> findById(Long userMediaId);

    Optional<UserMedia> findById(Long userId, Long mediaId);

    List<UserMedia> findMediaByUser(User user);

    List<UserMedia> findAllUserMedia();

    List<UserMedia> findUserMediaByStatus(MediaStatus mediaStatus);

    UserMedia update(UserMedia userMedia);

    boolean existsById(Long userMediaId);

    boolean existsById(Long userId, Long mediaId);

    boolean deleteByUserAndMedia(User user, Media media);

    boolean deleteById(Long userMediaId);
}

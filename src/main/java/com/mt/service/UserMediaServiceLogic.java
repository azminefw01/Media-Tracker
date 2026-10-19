package com.mt.service;

import com.mt.auth.AuthorizationException;
import com.mt.auth.AuthorizationService;
import com.mt.auth.UserSession;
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
    private UserSession userSession;
    private AuthorizationService authorizationService;

//    public UserMediaServiceLogic(UserMediaRepository userMediaRepository) {
//        this.userMediaRepository = userMediaRepository;
//    }

    public UserMediaServiceLogic(UserMediaRepository userMediaRepository, UserSession userSession, AuthorizationService authorizationService) {
        this.userMediaRepository = userMediaRepository;
        this.userSession = userSession;
        this.authorizationService = authorizationService;
    }


    // C

//    @Override
//    public UserMedia createUserMedia(UserMedia userMedia) {
//        if (userMedia == null) {
//            throw new IllegalArgumentException("UserMedia must not be null");
//        }
//
//        if (userMedia.getUserId() == null || userMedia.getMediaId() == null) {
//            throw new IllegalArgumentException("Media Id and User id can't be null!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        if (userMediaRepository.existsById(userMedia.getUserId(), userMedia.getMediaId())) {
//            throw new IllegalArgumentException("The Media is already in the User's library!");
//        }
//
//        return userMediaRepository.save(userMedia.getUserId(), userMedia.getMediaId());
//
//    }

    @Override
    public UserMedia createUserMedia(Media media) {

        if (userSession.getCurrentUser() == null ||
                userSession.getCurrentUserId() == null) {
            throw new AuthorizationException(
                    "No user is currently logged in!"
            );
        }

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException(
                    "Media and its ID cannot be null!"
            );
        }

        Long userId = userSession.getCurrentUserId();
        Long mediaId = media.getMediaId();

        if (userMediaRepository.existsById(userId, mediaId)) {
            throw new IllegalArgumentException(
                    "This media is already in your library!"
            );
        }

        return userMediaRepository.save(userId, mediaId);
    }


    // R

    @Override
    public Optional<UserMedia> findUserMediaById(Long userMediaId) {

        if (userMediaId == null) {
            throw new IllegalArgumentException(
                    "UserMedia ID cannot be null!"
            );
        }

        Optional<UserMedia> userMedia =
                userMediaRepository.findById(userMediaId);

        userMedia.ifPresent(authorizationService::requireOwner);

        return userMedia;
    }

    @Override
    public Optional<UserMedia> findUserMediaById(
            Long userId, Long mediaId) {

        if (userId == null || mediaId == null) {
            throw new IllegalArgumentException(
                    "User ID and Media ID cannot be null!"
            );
        }

        if (!userSession.isLoggedIn()) {
            throw new AuthorizationException(
                    "No user is currently logged in!"
            );
        }

        if (!userId.equals(userSession.getCurrentUserId())) {
            throw new AuthorizationException(
                    "You cannot access another user's media library!"
            );
        }

        Optional<UserMedia> userMedia =
                userMediaRepository.findById(userId, mediaId);

        userMedia.ifPresent(authorizationService::requireOwner);

        return userMedia;
    }

    @Override
    public List<UserMedia> findAllUserMedia() {
        throw new UnsupportedOperationException(
                "Retrieving all users' media libraries is reserved for administrators."
        );
    }

    @Override
    public List<UserMedia> findAllUserMediaByUser(User user) {

        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException(
                    "User and User ID cannot be null!"
            );
        }

        if (!userSession.isLoggedIn()) {
            throw new AuthorizationException(
                    "No user is currently logged in!"
            );
        }

        if (!user.getUserId().equals(userSession.getCurrentUserId())) {
            throw new AuthorizationException(
                    "You cannot access another user's media library!"
            );
        }

        return userMediaRepository.findMediaByUser(user);
    }



    // U

    @Override
    public UserMedia updateUserMedia(UserMedia userMedia) {

        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException(
                    "UserMedia and its ID cannot be null!"
            );
        }

        UserMedia existingUserMedia = userMediaRepository
                .findById(userMedia.getUserMediaId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "UserMedia record does not exist!"
                ));

        authorizationService.requireOwner(existingUserMedia);

        if (userMedia.getMediaStatus() == null) {
            throw new IllegalArgumentException(
                    "Media status cannot be null!"
            );
        }

        // Apply only the mutable fields to the authorized record.
        existingUserMedia.setMediaStatus(userMedia.getMediaStatus());
        existingUserMedia.setCompletedAt(userMedia.getCompletedAt());

        return userMediaRepository.update(existingUserMedia);
    }


    // D

    @Override
    public boolean deleteUserMedia(Long userMediaId) {

        if (userMediaId == null) {
            throw new IllegalArgumentException(
                    "UserMedia ID cannot be null!"
            );
        }

        UserMedia userMedia = userMediaRepository
                .findById(userMediaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "UserMedia record does not exist!"
                ));

        authorizationService.requireOwner(userMedia);

        return userMediaRepository.deleteById(userMediaId);
    }

    @Override
    public boolean deleteUserMedia(User user, Media media) {

        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException(
                    "User and User ID cannot be null!"
            );
        }

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException(
                    "Media and Media ID cannot be null!"
            );
        }

        authorizationService.requireOwner(user);

        return userMediaRepository.deleteByUserAndMedia(user, media);
    }


    // Helper methods

    @Override
    public boolean existsById(Long userId, Long mediaId) {
        if (userId == null || mediaId == null) {
            throw new IllegalArgumentException("User Id or Media Id can't be null!");
        }

        if (!userId.equals(userSession.getCurrentUserId())) {
            throw new AuthorizationException("You are not authorized to check this user's media library!");
        }

        return userMediaRepository.existsById(userId, mediaId);
    }

    @Override
    public boolean existsById(Long userMediaId) {
        if (userMediaId == null) {
            throw new IllegalArgumentException("User-Media Id can't be null!");
        }

        Optional<UserMedia> userMedia = userMediaRepository.findById(userMediaId);

        if (userMedia.isEmpty()) {
            throw new IllegalArgumentException("The User-Media Id does not exist!");
        }

        authorizationService.requireOwner(userMedia.get());

        return userMediaRepository.existsById(userMediaId);
    }

    private UserMedia getAuthorizedUserMedia(UserMedia userMedia) {
        if (userMedia == null || userMedia.getUserMediaId() == null) {
            throw new IllegalArgumentException("UserMedia and its ID cannot be null!");
        }

        UserMedia existing = userMediaRepository.findById(userMedia.getUserMediaId())
                .orElseThrow(() -> new IllegalArgumentException("UserMedia record does not exist!"));

        authorizationService.requireOwner(existing);

        return existing;
    }


    // Action methods

    @Override
    public UserMedia startMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.startMedia();

        return updateUserMedia(authorized);
    }

    @Override
    public UserMedia pauseMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.pauseMedia();

        return updateUserMedia(authorized);
    }

    @Override
    public UserMedia dropMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.dropMedia();

        return updateUserMedia(authorized);
    }

    @Override
    public UserMedia resumeMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.resumeMedia();

        return updateUserMedia(authorized);
    }

    @Override
    public UserMedia completeMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.completeMedia();

        return updateUserMedia(authorized);
    }

    @Override
    public UserMedia replayMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.replayMedia();

        return updateUserMedia(authorized);
    }

    @Override
    public UserMedia backlogMedia(UserMedia userMedia) {
        UserMedia authorized = getAuthorizedUserMedia(userMedia);

        authorized.backlogMedia();

        return updateUserMedia(authorized);
    }


//    @Override
//    public UserMedia startMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.startMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia pauseMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.pauseMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia dropMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.dropMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia resumeMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.resumeMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    public UserMedia completeMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media doesn't exist!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.completeMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia replayMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.replayMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia backlogMedia(UserMedia userMedia) {
//        if (userMedia == null || userMedia.getUserMediaId() == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        if (!userMediaRepository.existsById(userMedia.getUserMediaId())) {
//            throw new IllegalArgumentException("The User-Media Id does not exist!");
//        }
//
//        authorizationService.requireOwner(userMedia);
//
//        userMedia.backlogMedia();
//
//        return updateUserMedia(userMedia);
//    }


//    @Override
//    public UserMedia startMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));
//
//        userMedia.startMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia pauseMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));
//
//        userMedia.pauseMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia dropMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));
//
//        userMedia.dropMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia resumeMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));
//
//        userMedia.resumeMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia completeMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media doesn't exist!"));
//
//        userMedia.completeMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia replayMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media does not exist!"));
//
//        userMedia.replayMedia();
//
//        return updateUserMedia(userMedia);
//    }
//
//    @Override
//    public UserMedia backlogMedia(Long userMediaId) {
//        if (userMediaId == null) {
//            throw new IllegalArgumentException("User-Media Id can't be null!");
//        }
//
//        UserMedia userMedia = findUserMediaById(userMediaId)
//                .orElseThrow(() -> new IllegalArgumentException("User-Media does not exist!"));
//
//        userMedia.backlogMedia();
//
//        return updateUserMedia(userMedia);
//    }

}

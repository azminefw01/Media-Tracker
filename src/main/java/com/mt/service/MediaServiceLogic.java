package com.mt.service;

import com.mt.auth.AuthorizationService;
import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.MediaStatus;
import com.mt.repository.MediaRepository;

import java.util.List;
import java.util.Optional;

public class MediaServiceLogic implements MediaService {
    private final MediaRepository mediaRepository;
    private final AuthorizationService authorizationService;

    public MediaServiceLogic(MediaRepository mediaRepository, AuthorizationService authorizationService) {
        this.mediaRepository = mediaRepository;
        this.authorizationService = authorizationService;
    }


    @Override
    public Media createMedia(String title, MediaType mediaType) {
        authorizationService.requireLogin();

        Media media = new Media(title, mediaType);

        if (mediaRepository.existsByTitleAndMediaType(
                media.getTitle(), media.getMediaType())) {
            throw new IllegalArgumentException(
                    "Media already exists!"
            );
        }

        return mediaRepository.save(media);
    }


    @Override
    public Optional<Media> findMediaById(Long mediaId) {
        if (mediaId == null) {
            throw new IllegalArgumentException("Media Id cannot be null");
        }

        authorizationService.requireLogin();

        return mediaRepository.findById(mediaId);
    }

    @Override
    public List<Media> findAllMedia() {
        authorizationService.requireLogin();

        return mediaRepository.findAll();
    }

    @Override
    public List<Media> findAllMediaByMediaType(MediaType mediaType) {
        authorizationService.requireLogin();

        if (mediaType == null) {
            throw new IllegalArgumentException(
                    "Media type cannot be null!"
            );
        }

        return mediaRepository.findByMediaType(mediaType);
    }


    private Media updateMedia(Media media) {
        authorizationService.requireLogin();

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException(
                    "Media and its ID cannot be null!"
            );
        }

        return mediaRepository.update(media);
    }


    private boolean deleteMediaById(Long mediaId) {
        authorizationService.requireLogin();

        if (mediaId == null) {
            throw new IllegalArgumentException("Media Id cannot be null!");
        }

        if (!mediaRepository.existsById(mediaId)) {
            throw new IllegalArgumentException("Failed to delete media with id: " + mediaId);
        }

        return mediaRepository.deleteById(mediaId);
    }

    private boolean deleteMediaByMedia(Media media) {
        authorizationService.requireLogin();

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Invalid user!");
        }

        if (!mediaRepository.existsById(media.getMediaId())) {
            throw new IllegalArgumentException("Failed to delete media: " + media);
        }

        return mediaRepository.deleteByMedia(media);
    }


    private Media changeTitle(Media media, String newTitle) {
        authorizationService.requireLogin();

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Media ID cannot be null while updating");
        }

        if (newTitle == null || newTitle.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank!");
        }

        if (newTitle.equals(media.getTitle())) {
            throw new IllegalArgumentException("Title cannot be the same!");
        }

        media.setTitle(newTitle);

        return updateMedia(media);
    }

    private Media changeMediaType(Media media, MediaType newMediaType) {
        authorizationService.requireLogin();

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Media ID cannot be null while changing!");
        }

        if (newMediaType == null) {
            throw new IllegalArgumentException("Media type cannot be null");
        }

        media.setMediaType(newMediaType);

        return updateMedia(media);
    }

    @Override
    public List<Media> searchMediaByTitle(String title) {
        authorizationService.requireLogin();

        if (title == null) {
            throw new IllegalArgumentException("Title cannot be null!");
        }

        if (title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank!");
        }

        String normalizedTitle = title.strip();

        List<Media> mediaList = mediaRepository.findByTitle(normalizedTitle);

        if (mediaList.isEmpty()) {
            System.out.println("No media found with title: " + normalizedTitle);
            System.out.println(mediaList);
        }

        return mediaList;
    }

    @Override
    public List<Media> searchMediaByTitleAndMediaType(String title, MediaType mediaType) {
        authorizationService.requireLogin();

        if (mediaType == null || title == null) {
            throw new IllegalArgumentException("Media type and title cannot be null!");
        }

        if (title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank!");
        }

        String normalizedTitle = title.strip();

        List<Media> mediaList = mediaRepository.findByTitleAndMediaType(normalizedTitle, mediaType);

        if (mediaList.isEmpty()) {
            System.out.println("No media found with title: " + normalizedTitle);
            System.out.println(mediaList);
        }

        return mediaList;
    }

}

package com.mt.service;

import com.mt.model.Media;
import com.mt.model.MediaType;
import com.mt.model.MediaStatus;
import com.mt.repository.MediaRepository;

import java.util.List;
import java.util.Optional;

public class MediaServiceLogic implements MediaService {
    private MediaRepository mediaRepository;

    public MediaServiceLogic(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }


    @Override
    public Media createMedia(String title, MediaType mediaType) {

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

        return mediaRepository.findById(mediaId);
    }

    @Override
    public List<Media> findAllMedia() {
        return mediaRepository.findAll();
    }

    @Override
    public List<Media> findAllMediaByMediaType(MediaType mediaType) {

        if (mediaType == null) {
            throw new IllegalArgumentException(
                    "Media type cannot be null!"
            );
        }

        return mediaRepository.findByMediaType(mediaType);
    }


    @Override
    public Media updateMedia(Media media) {

        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException(
                    "Media and its ID cannot be null!"
            );
        }

        return mediaRepository.update(media);
    }


    @Override
    public boolean deleteMediaById(Long mediaId) {
        if (mediaId == null) {
            throw new IllegalArgumentException("Media Id cannot be null!");
        }

        if (!mediaRepository.existsById(mediaId)) {
            throw new IllegalArgumentException("Failed to delete media with id: " + mediaId);
        }

        return mediaRepository.deleteById(mediaId);
    }

    @Override
    public boolean deleteMediaByMedia(Media media) {
        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Invalid user!");
        }

        if (!mediaRepository.existsById(media.getMediaId())) {
            throw new IllegalArgumentException("Failed to delete media: " + media);
        }

        return mediaRepository.deleteByMedia(media);
    }


    @Override
    public Media changeTitle(Media media, String newTitle) {
        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Media ID cannot be null while updating");
        }

        if (newTitle.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank!");
        }

        if (newTitle.equals(media.getTitle())) {
            throw new IllegalArgumentException("Title cannot be the same!");
        }

        media.setTitle(newTitle);

        return updateMedia(media);
    }

    @Override
    public Media changeMediaType(Media media, MediaType newMediaType) {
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


    //        @Override
//    public List<Media> findAllByMediaStatus(MediaStatus mediaStatus) {
//        return mediaRepository.findByStatus(mediaStatus);
//    }
//
//    @Override
//    public List<Media> findAllMediaByUser(Long userId) {
//        if (userId == null) {
//            throw new IllegalArgumentException("UserId cannot be null");
//        } else {
//            return mediaRepository.findMediaByUser(userId);
//        }
//    }
//
//    @Override
//    public List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus) {
//        if (mediaType == null || mediaStatus == null) {
//            throw new IllegalArgumentException("No media in type " + mediaType + " or in status " + mediaStatus);
//        } else {
//            return mediaRepository.findMediaByTypeAndStatus(mediaType, mediaStatus);
//        }
//    }

}

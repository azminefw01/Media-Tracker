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
        if (title.isBlank() || mediaType == null) {
            throw new IllegalArgumentException("Title or mediaType is required");
        }

        Media media = new Media(title, mediaType);

        return mediaRepository.save(media);

    }

    @Override
    public Optional<Media> findMediaById(Long mediaId) {
        return mediaRepository.findById(mediaId);
    }

    @Override
    public List<Media> findAllMedia() {
        return mediaRepository.findAll();
    }

    @Override
    public List<Media> findAllMediaByMediaType(MediaType mediaType) {
        return mediaRepository.findByMediaType(mediaType);
    }

    @Override
    public boolean deleteMediaById(Long mediaId) {
        if (!mediaRepository.existsById(mediaId)) {
            return false;
        }

        return mediaRepository.deleteById(mediaId);
    }

    @Override
    public boolean deleteByMedia(Media media) {
        if (!mediaRepository.existsById(media.getMediaId())) {
            return false;
        }

        return mediaRepository.deleteByMedia(media);
    }

    @Override
    public Media updateMedia(Media media) {
        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Media ID cannot be null while updating");
        }

        if (!mediaRepository.existsById(media.getMediaId())) {
            throw new IllegalArgumentException("Media with ID " + media.getMediaId() + " does not exist");
        }

        return mediaRepository.update(media);
    }

//    @Override
//    public List<Media> findAllByMediaStatus(MediaStatus mediaStatus) {
//        return mediaRepository.findByStatus(mediaStatus);
//    }

//    @Override
//    public List<Media> findAllMediaByUser(Long userId) {
//        if (userId == null) {
//            throw new IllegalArgumentException("UserId cannot be null");
//        } else {
//            return mediaRepository.findMediaByUser(userId);
//        }
//    }

//    @Override
//    public List<Media> findMediaByTypeAndStatus(MediaType mediaType, MediaStatus mediaStatus) {
//        if (mediaType == null || mediaStatus == null) {
//            throw new IllegalArgumentException("No media in type " + mediaType + " or in status " + mediaStatus);
//        } else {
//            return mediaRepository.findMediaByTypeAndStatus(mediaType, mediaStatus);
//        }
//    }


    @Override
    public Media changeTitle(Media media, String newTitle) {
        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Media ID cannot be null while updating");
        }

        if (newTitle.isBlank() || newTitle.equals(media.getTitle())) {
            throw new IllegalArgumentException("Title cannot be blank or the same!");
        }

        media.setTitle(newTitle);

        return updateMedia(media);
    }

    @Override
    public Media changeType(Media media, MediaType newMediaType) {
        if (media == null || media.getMediaId() == null) {
            throw new IllegalArgumentException("Media ID cannot be null while updating");
        }

        if (newMediaType == null) {
            throw new IllegalArgumentException("Media type cannot be null");
        }

        media.setMediaType(newMediaType);

        return updateMedia(media);
    }
}

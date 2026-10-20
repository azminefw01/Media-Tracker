package com.mt.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Media {
    private Long mediaId;
    private String title;
    private MediaType mediaType;
    private LocalDateTime insertedAt;
//    private LocalDateTime completedAt;
//    private MediaStatus status;
//    private Long userId;

    public Media(String title, MediaType mediaType) {
        this.setTitle(title);
        this.setMediaType(mediaType);
        this.insertedAt = LocalDateTime.now();
    }

    public Media(Long mediaId, String title, MediaType mediaType, LocalDateTime insertedAt) {
        this.mediaId = mediaId;
        this.title = title;
        this.mediaType = mediaType;
        this.insertedAt = insertedAt;
    }

    public Long getMediaId() {
        return mediaId;
    }

    public void setMediaId(Long mediaId) {
        this.mediaId = mediaId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or empty!");
        }

        this.title = title;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public void setMediaType(MediaType mediaType) {
        if (mediaType == null) {
            throw new IllegalArgumentException("Media type cannot be null!");
        }

        this.mediaType = mediaType;
    }

    public LocalDateTime getInsertedAt() {
        return insertedAt;
    }

//    public void setInsertedAt(LocalDateTime insertedAt) {
//        this.insertedAt = insertedAt;
//    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Media media)) return false;

        return mediaId != null && mediaId.equals(media.mediaId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Media{" +
                "mediaId=" + mediaId +
                ", title='" + title + '\'' +
                ", mediaType=" + mediaType +
                ", insertedAt=" + insertedAt +
                '}';
    }
}


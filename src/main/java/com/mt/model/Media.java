package com.mt.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Media {
    private Long mediaId;
    private String title;
    private MediaType mediaType;
    private LocalDateTime addedAt;
    private LocalDateTime completedAt;
    private MediaStatus status;
    private Long userId;

    public Media(String title, MediaType mediaType) {
        this.title = title;
        this.mediaType = mediaType;
        this.addedAt = LocalDateTime.now();
        this.status = MediaStatus.TODO;
    }

    public Media(long mediaId, long userId, String title, MediaType mediaType, LocalDateTime addedAt, LocalDateTime completedAt, MediaStatus status) {
        this.mediaId = mediaId;
        this.userId = userId;
        this.title = title;
        this.mediaType = mediaType;
        this.addedAt = addedAt;
        this.completedAt = completedAt;
        this.status = status;
    }

    public Long getMediaId() {
        return mediaId;
    }

    public void setMediaId(long mediaId) {
        this.mediaId = mediaId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public void setMediaType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public MediaStatus getStatus() {
        return status;
    }

    public void setStatus(MediaStatus status) {
        this.status = status;
    }

    public Long getUserId() { return userId;}

    public void setUserId(Long userId) { this.userId = userId;}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Media media = (Media) o;
        return mediaId == media.mediaId;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(mediaId);
    }

    @Override
    public String toString() {
        return "Media{" +
                "mediaId=" + mediaId +
                ", title='" + title + '\'' +
                ", mediaType=" + mediaType +
                ", addedAt=" + addedAt +
                ", completedAt=" + completedAt +
                ", status=" + status +
                ", userId=" + userId +
                '}';
    }
}


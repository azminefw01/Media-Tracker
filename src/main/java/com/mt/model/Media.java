package com.mt.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Media {
    private Long id;
    private String title;
    private MediaType mediaType;
    private LocalDateTime addedAt;
    private LocalDateTime completedAt;
    private MediaStatus status;

    public Media(String title, MediaType mediaType) {
        this.title = title;
        this.mediaType = mediaType;
        this.addedAt = LocalDateTime.now();
        this.status = MediaStatus.TODO;
    }

    public Media(long id, String title, MediaType mediaType, LocalDateTime addedAt, LocalDateTime completedAt, MediaStatus status) {
        this.id = id;
        this.title = title;
        this.mediaType = mediaType;
        this.addedAt = addedAt;
        this.completedAt = completedAt;
        this.status = status;
    }

    public Long getMediaId() {
        return id;
    }

    public void setMediaId(long id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Media media = (Media) o;
        return id == media.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}


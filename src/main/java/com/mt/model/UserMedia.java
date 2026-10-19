package com.mt.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class UserMedia {
    private Long userMediaId;
    private Long userId;
    private Long mediaId;
    private MediaStatus mediaStatus;
    private LocalDateTime addedAt;
    private LocalDateTime completedAt;

    public UserMedia (Long userId, Long mediaId) {
        this.userId = userId;
        this.mediaId = mediaId;
        this.addedAt = LocalDateTime.now();
        this.mediaStatus = MediaStatus.TODO;
    }

    public UserMedia(Long userMediaId, Long userId,Long mediaId, MediaStatus mediaStatus, LocalDateTime addedAt, LocalDateTime completedAt) {
        this.userMediaId = userMediaId;
        this.userId = userId;
        this.mediaId = mediaId;
        this.mediaStatus = mediaStatus;
        this.addedAt = addedAt;
        this.completedAt = completedAt;
    }

    public Long getUserMediaId() {
        return userMediaId;
    }

    public void setUserMediaId(Long userMediaId) {
        this.userMediaId = userMediaId;
    }

    public Long getMediaId() {
        return mediaId;
    }

    public void setMediaId(Long mediaId) {
        this.mediaId = mediaId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public MediaStatus getMediaStatus() {
        return mediaStatus;
    }

    public void setMediaStatus(MediaStatus mediaStatus) {
        this.mediaStatus = mediaStatus;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

//    public void setAddedAt(LocalDateTime addedAt) {
//        this.addedAt = addedAt;
//    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserMedia userMedia = (UserMedia) o;
        return Objects.equals(userMediaId, userMedia.userMediaId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(userMediaId);
    }

    @Override
    public String toString() {
        return "UserMedia{" +
                "userMediaId=" + userMediaId +
                ", mediaId=" + mediaId +
                ", userId=" + userId +
                ", mediaStatus=" + mediaStatus +
                ", addedAt=" + addedAt +
                ", completedAt=" + completedAt +
                '}';
    }

    public void startMedia() {
        if (mediaStatus != MediaStatus.TODO) {
            throw new IllegalArgumentException("Only TODO Media can be started!");
        }

        this.mediaStatus = MediaStatus.IN_PROGRESS;
    }

    public void pauseMedia() {
        if (mediaStatus != MediaStatus.IN_PROGRESS) {
            throw new IllegalArgumentException("Only IN_PROGRESS Media can be paused!");
        }

        this.mediaStatus = MediaStatus.PAUSED;
    }

    // Drop Media works by manual input from the user
    public void dropMedia() {
        if (mediaStatus != MediaStatus.IN_PROGRESS && mediaStatus != MediaStatus.PAUSED && mediaStatus != MediaStatus.BACKLOG) {
            throw new IllegalArgumentException("Only Media that have been started in some way can be dropped!");
        }

        this.mediaStatus = MediaStatus.DROPPED;
    }

    public void resumeMedia() {

        if (mediaStatus != MediaStatus.PAUSED &&
                mediaStatus != MediaStatus.DROPPED &&
                mediaStatus != MediaStatus.BACKLOG) {

            throw new IllegalArgumentException(
                    "Only PAUSED, DROPPED, or BACKLOG media can be resumed!"
            );
        }

        this.mediaStatus = MediaStatus.IN_PROGRESS;
    }

    public void completeMedia() {

        if (mediaStatus == MediaStatus.TODO) {
            throw new IllegalArgumentException(
                    "TODO media cannot be completed before being started!"
            );
        }

        if (mediaStatus == MediaStatus.COMPLETED) {
            return;
        }

        this.mediaStatus = MediaStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
    }

    public boolean isComplete() {
        return mediaStatus == MediaStatus.COMPLETED;
    }

    public void replayMedia() {
        if (mediaStatus != MediaStatus.COMPLETED) {
            throw new IllegalArgumentException("Only COMPLETED Media can be replayed!");
        }

        this.mediaStatus = MediaStatus.IN_PROGRESS;
        this.setCompletedAt(null);
    }

    // Backlog Media works automatically after not playing a certain amount of time
    public void backlogMedia() {
        if (mediaStatus != MediaStatus.IN_PROGRESS && mediaStatus != MediaStatus.PAUSED ) {
            throw new IllegalArgumentException("Only Media that have started in some way can be backlogged!");
        }

        this.mediaStatus = MediaStatus.BACKLOG;
    }

}

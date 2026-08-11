package com.mt.service;

import com.mt.model.Media;
import com.mt.model.MediaType;

import java.util.List;

public class MediaServiceLogic implements MediaService {

    @Override
    public Media createMedia(String title, MediaType mediaType) {
        return null;
    }

    @Override
    public Media findMediaById(long Id) {
        return null;
    }

    @Override
    public List<Media> findAllMedia() {
        return List.of();
    }

    @Override
    public List<Media> findAllMediaByMediaType(MediaType mediaType) {
        return List.of();
    }

    @Override
    public boolean deleteMediaById(long Id) {
        return false;
    }

    @Override
    public boolean deleteByMedia(Media media) {
        return false;
    }

    @Override
    public Media updateMedia(Media media) {
        return null;
    }
}

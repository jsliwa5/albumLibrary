package com.example.albumlibrary.application.album.results;

import com.example.albumlibrary.domain.album.Track;

import java.util.List;

//result without reviews
public record AlbumResult(
        Long albumId,
        String title,
        String genre,
        String imageUrl,
        List<Long> artistIds,
        List<Track> tracks
) {}

package com.example.albumlibrary.application.album;

import com.example.albumlibrary.application.album.results.AlbumResult;
import com.example.albumlibrary.application.album.results.ReviewResult;

import java.util.List;

public interface AlbumQueryService {

    AlbumResult getAlbumById(Long id);
    List<ReviewResult> getLastReviews(Long albumId, Integer limit);
}

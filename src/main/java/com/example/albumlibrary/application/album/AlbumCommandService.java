package com.example.albumlibrary.application.album;

import com.example.albumlibrary.application.album.commands.AddReviewCommand;
import com.example.albumlibrary.application.album.commands.CreateAlbumCommand;
import com.example.albumlibrary.application.album.results.AlbumResult;
import com.example.albumlibrary.application.album.results.ReviewResult;


public interface AlbumCommandService {

    AlbumResult addNewAlbum(CreateAlbumCommand command);
    ReviewResult addNewReview(Long albumId, AddReviewCommand command, String username);
}

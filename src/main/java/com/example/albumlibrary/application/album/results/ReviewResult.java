package com.example.albumlibrary.application.album.results;

import java.time.LocalDateTime;

public record ReviewResult(
        Long reviewId,
        Long userId,
        Integer rating,
        String content,
        LocalDateTime createdAt
) {}

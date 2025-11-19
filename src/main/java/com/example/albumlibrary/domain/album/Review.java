package com.example.albumlibrary.domain.album;

import lombok.*;

import java.time.LocalDateTime;

@Getter
public class Review {

    private final Long reviewId;
    private final Long userId;
    private Integer rating;
    private String content;
    private final LocalDateTime createdAt;


    private Review(Long reviewId, Long userId, Integer rating, String content) { //used for creating new one
        if (userId == null) throw new IllegalArgumentException("User ID is required.");
        if (rating == null || rating < 1 || rating > 5)
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        if (content == null || content.isBlank())
            throw new IllegalArgumentException("Review content cannot be blank.");

        this.reviewId = reviewId;
        this.userId = userId;
        this.rating = rating;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    private Review(Long reviewId, Long userId, Integer rating, String content,  LocalDateTime createdAt) { //used for restoring
        this.reviewId = reviewId;
        this.userId = userId;
        this.rating = rating;
        this.content = content;
        this.createdAt = createdAt;
    }

    public static Review createNew(Long userId, Integer rating, String content) {
        return new Review(null, userId, rating, content);
    }

    public static Review restore(Long reviewId, Long userId, Integer rating, String content, LocalDateTime createdAt) {
        return new Review(reviewId, userId, rating, content,  createdAt);
    }

    public void updateRating(Integer rating) {
        if (rating == null || rating < 1 || rating > 5)
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        this.rating = rating;
    }

    public void updateContent(String newContent) {
        if (newContent == null || newContent.isBlank())
            throw new IllegalArgumentException("Content cannot be empty.");
        this.content = newContent;
    }
}

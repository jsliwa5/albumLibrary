package com.example.albumlibrary.domain.album;

import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Getter
public class Album {

    private final Long albumId;
    private String title;
    private String genre;
    private String imageUrl;
    private final List<Long> artistIds;
    private final List<Review> reviews = new ArrayList<>();
    private final List<Track> tracks = new ArrayList<>();

    private Album(Long albumId, String title, String genre, String imageUrl, List<Long> artistIds, List<Track> tracks) {

        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Album title cannot be blank.");

        if (genre == null || genre.isBlank())
            throw new IllegalArgumentException("Album genre cannot be blank.");

        if (artistIds == null || artistIds.isEmpty())
            throw new IllegalArgumentException("At least one artist is required.");

        if (tracks == null || tracks.isEmpty())
            throw new IllegalArgumentException("Album must contain at least one track.");

        this.albumId = albumId;
        this.title = title;
        this.genre = genre;
        this.imageUrl = imageUrl;
        this.artistIds = new ArrayList<>(artistIds);
        this.tracks.addAll(tracks);
    }

    private Album(Long albumId, String title, String genre, String imageUrl, List<Long> artistIds, List<Track> tracks, List<Review> reviews) {

        this.albumId = albumId;
        this.title = title;
        this.genre = genre;
        this.imageUrl = imageUrl;
        this.artistIds = new ArrayList<>(artistIds);
        this.tracks.addAll(tracks);
        this.reviews.addAll(reviews);
    }

    public static Album createNew(String title, String genre, String imageUrl, List<Long> artistIds, List<Track> tracks) {
        return new Album(null, title, genre, imageUrl, artistIds, tracks);
    }

    public void changeTitle(String title) { this.title = title; }
    public void changeGenre(String genre) { this.genre = genre; }
    public void changeImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public void addReview(Long userId, Integer rating, String content) {
        this.reviews.add(Review.createNew(userId,rating, content));
    }

    public static Album restore(Long albumId, String title, String genre, String imageUrl,
                                List<Long> artistIds, List<Track> tracks, List<Review> reviews) {

        return new Album(albumId, title, genre, imageUrl, artistIds, tracks, reviews);
    }

    public void removeReview(Review review) {
        this.reviews.remove(review);
    }

    public void addTrack(Track track) { this.tracks.add(track); }
    public void removeTrack(Track track) { this.tracks.remove(track); }

    public Double getAverageRating() {
        return reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }

    public List<Review> getReviews() { return List.copyOf(reviews); }
    public List<Track> getTracks() { return List.copyOf(tracks); }
}

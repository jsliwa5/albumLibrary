package com.example.albumlibrary.domain.album;

import lombok.*;


@Value
public class Track {

    String title;
    String duration;

    private Track (String title, String duration) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required for a track.");
        }

        if (!duration.matches("\\d+:\\d{2}")) {
            throw new IllegalArgumentException("Invalid duration format.");
        }
        this.title = title;
        this.duration = duration;
    }

    public static Track of(String title, String duration) {
        return new Track(title, duration);
    }

}

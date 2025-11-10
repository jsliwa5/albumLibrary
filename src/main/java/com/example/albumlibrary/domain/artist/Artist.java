package com.example.albumlibrary.domain.artist;

import lombok.Getter;

@Getter
public class Artist {

    private final Long artistId;
    private String stageName;
    private String firstName;
    private String lastName;
    private String imageUrl;

    private Artist(Long artistId, String stageName, String firstName,
                  String lastName, String imageUrl) {

        if (stageName == null || stageName.isBlank()) {
            throw new IllegalArgumentException("Artist name cannot be empty.");
        }

        this.artistId = artistId;
        this.stageName = stageName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.imageUrl = imageUrl;
    }

    public static Artist createNew(String stageName, String firstName,
                                   String lastName, String imageUrl) {
        return new Artist (
                null, // JPA will set the id
                stageName,
                firstName,
                lastName,
                imageUrl
        );
    }

    public static Artist restore(Long artistId, String stageName, String firstName,
                                 String lastName, String imageUrl) {
        return new Artist (
                artistId,
                stageName,
                firstName,
                lastName,
                imageUrl
        );
    }



    public void updateFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void updateLastName(String lastName) {
        this.lastName = lastName;
    }

    public void updateImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void updateStageName(String stageName) {
        this.stageName = stageName;
    }


}

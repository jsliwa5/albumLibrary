package com.example.albumlibrary.application.artist.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ArtistResponseDto {
    private Long artistId;
    private String stageName;
    private String firstName;
    private String lastName;
    private String imageUrl;
}

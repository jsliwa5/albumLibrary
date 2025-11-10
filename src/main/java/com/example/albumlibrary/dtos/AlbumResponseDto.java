package com.example.albumlibrary.dtos;

import com.example.albumlibrary.application.artist.dto.ArtistResponseDto;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class AlbumResponseDto {
    private long albumId;
    private String name;
    private Set<ArtistResponseDto> artists;
    private String imageUrl;
}

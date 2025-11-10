package com.example.albumlibrary.application.artist;

import com.example.albumlibrary.application.artist.dto.ArtistResponseDto;

import java.util.List;

public interface ArtistQueryService {

    ArtistResponseDto findByArtistId(Long artistId);
    List<ArtistResponseDto> findByStageName(String artistName);

}

package com.example.albumlibrary.application.artist;

import com.example.albumlibrary.application.artist.commands.CreateArtistCommand;
import com.example.albumlibrary.application.artist.dto.ArtistResponseDto;

public interface ArtistCommandService {

    ArtistResponseDto createNewArtist(CreateArtistCommand command);
}

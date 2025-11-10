package com.example.albumlibrary.application.artist;

import com.example.albumlibrary.application.artist.commands.CreateArtistCommand;
import com.example.albumlibrary.application.artist.dto.ArtistResponseDto;
import com.example.albumlibrary.domain.artist.Artist;
import com.example.albumlibrary.domain.artist.ArtistRepository;
import org.springframework.stereotype.Service;

@Service
public class ArtistCommandServiceImpl  implements ArtistCommandService {

    private final ArtistRepository artistRepository;

    public ArtistCommandServiceImpl(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    private ArtistResponseDto mapToDto(Artist artist) {

        ArtistResponseDto artistResponseDto = new ArtistResponseDto();
        artistResponseDto.setArtistId(artist.getArtistId());
        artistResponseDto.setStageName(artist.getStageName());
        artistResponseDto.setFirstName(artist.getFirstName());
        artistResponseDto.setLastName(artist.getLastName());
        artistResponseDto.setImageUrl(artist.getImageUrl());

        return artistResponseDto;
    }

    @Override
    public ArtistResponseDto createNewArtist(CreateArtistCommand command) {

        Artist artistToBeSaved = Artist.createNew(
                command.getStageName(),
                command.getFirstName(),
                command.getLastName(),
                command.getImageUrl()
        );

        Artist savedArtist = artistRepository.save(artistToBeSaved);
        System.out.println(savedArtist.getArtistId() + " " + savedArtist.getStageName() + " " + savedArtist.getFirstName() + " " + savedArtist.getLastName());
        return  mapToDto(savedArtist);
    }
}

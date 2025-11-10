package com.example.albumlibrary.application.artist;

import com.example.albumlibrary.application.artist.dto.ArtistResponseDto;
import com.example.albumlibrary.domain.artist.Artist;
import com.example.albumlibrary.domain.artist.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArtistQueryServiceImpl implements ArtistQueryService {

    private final ArtistRepository artistRepository;

    private ArtistResponseDto mapToDto(Artist artist) {

        ArtistResponseDto artistResponseDto = new ArtistResponseDto();
        artistResponseDto.setArtistId(artist.getArtistId());
        artistResponseDto.setStageName(artist.getStageName());
        artistResponseDto.setFirstName(artist.getFirstName());
        artistResponseDto.setLastName(artist.getLastName());
        artistResponseDto.setImageUrl(artist.getImageUrl());

        return artistResponseDto;
    }

    public ArtistQueryServiceImpl(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    @Override
    public ArtistResponseDto findByArtistId(Long artistId) {

        Artist artistEntity = artistRepository.findById(artistId);

        return mapToDto(artistEntity);
    }

    @Override
    public List<ArtistResponseDto> findByStageName(String artistName) {

        List<Artist> artistEntities = artistRepository.findByStageName(artistName);

        return  artistEntities.stream().map(this::mapToDto).toList();
    }
}

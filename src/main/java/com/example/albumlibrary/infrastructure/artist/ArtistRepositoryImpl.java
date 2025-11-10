package com.example.albumlibrary.infrastructure.artist;

import com.example.albumlibrary.domain.artist.Artist;
import com.example.albumlibrary.domain.artist.ArtistRepository;
import com.example.albumlibrary.infrastructure.artist.mappers.ArtistMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ArtistRepositoryImpl implements ArtistRepository {

    private final ArtistJpaRepository artistJpaRepository;
    private final ArtistMapper artistMapper;

    public ArtistRepositoryImpl(ArtistJpaRepository artistJpaRepository, ArtistMapper artistMapper) {
        this.artistJpaRepository = artistJpaRepository;
        this.artistMapper = artistMapper;
    }

    @Override
    public List<Artist> findByStageName(String name) {

        return artistJpaRepository.findByStageName(name)
                .stream()
                .map(artistMapper::toDomainEntity)
                .toList();
    }

    @Override
    public Artist findById(Long id) {

        Optional<ArtistJpaEntity> jpaEntity = artistJpaRepository.findById(id);
        if (jpaEntity.isPresent()) {
            return artistMapper.toDomainEntity(jpaEntity.get());
        }

        return null; //reminder to handle Exeptions!

    }

    @Override
    public Artist save(Artist artist) {

        ArtistJpaEntity savedArtist = artistJpaRepository.save(artistMapper.toJpaEntity(artist));

        return artistMapper.toDomainEntity(savedArtist);
    }

    @Override
    public void update(Artist artist) {

    }

    @Override
    public void delete(Long id) {

    }
}

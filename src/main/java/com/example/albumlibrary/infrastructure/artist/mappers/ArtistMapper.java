package com.example.albumlibrary.infrastructure.artist.mappers;

import com.example.albumlibrary.domain.artist.Artist;
import com.example.albumlibrary.infrastructure.artist.ArtistJpaEntity;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class ArtistMapper {

    public Artist toDomainEntity(ArtistJpaEntity jpaEntity) {

        return Artist.restore(
                jpaEntity.getArtist_id(),
                jpaEntity.getStageName(),
                jpaEntity.getFirstName(),
                jpaEntity.getLastName(),
                jpaEntity.getImageUrl()
        );
    }

    public ArtistJpaEntity toJpaEntity(Artist artist) {

        ArtistJpaEntity jpaEntity = new ArtistJpaEntity();

        jpaEntity.setArtist_id(artist.getArtistId());
        jpaEntity.setStageName(artist.getStageName());
        jpaEntity.setFirstName(artist.getFirstName());
        jpaEntity.setLastName(artist.getLastName());
        jpaEntity.setImageUrl(artist.getImageUrl());

        if (artist.getArtistId() == null) {
            jpaEntity.setAlbums(Collections.emptyList());
        } else {
            jpaEntity.setAlbums(null);
        }

        return jpaEntity;
    }

}

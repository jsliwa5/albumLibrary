package com.example.albumlibrary.infrastructure.album.mappers;

import com.example.albumlibrary.domain.album.Album;
import com.example.albumlibrary.infrastructure.album.AlbumJpaEntity;
import com.example.albumlibrary.infrastructure.album.ReviewJpaEntity;
import com.example.albumlibrary.infrastructure.album.TrackJpaEntity;
import com.example.albumlibrary.infrastructure.artist.ArtistJpaEntity;
import com.example.albumlibrary.infrastructure.artist.ArtistJpaRepository;
import com.example.albumlibrary.infrastructure.user.UserJpaEntity;
import com.example.albumlibrary.infrastructure.user.UserJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AlbumMapper {

    private final TrackMapper trackMapper;
    private final ReviewMapper reviewMapper;
    private final UserJpaRepository userRepository;
    private final ArtistJpaRepository artistRepository;

    public AlbumMapper(TrackMapper trackMapper, ReviewMapper reviewMapper, UserJpaRepository userRepository, ArtistJpaRepository artistRepository) {
        this.trackMapper = trackMapper;
        this.reviewMapper = reviewMapper;
        this.userRepository = userRepository;
        this.artistRepository = artistRepository;
    }

    public Album toDomainEntity(AlbumJpaEntity jpaEntity){

        return Album.restore(
                jpaEntity.getAlbum_id(),
                jpaEntity.getTitle(),
                jpaEntity.getGenre(),
                jpaEntity.getImageUrl(),
                jpaEntity.getArtists().stream().map(ArtistJpaEntity::getArtist_id).toList(),
                jpaEntity.getTrackList().stream().map(trackMapper::toDomainEntity).collect(Collectors.toList()),
                jpaEntity.getReviews().stream().map(reviewMapper::toDomainEntity).collect(Collectors.toList())
        );
    }

    public AlbumJpaEntity toJpaEntity(Album album) {

        AlbumJpaEntity jpaEntity = new AlbumJpaEntity();

        jpaEntity.setAlbum_id(album.getAlbumId());
        jpaEntity.setTitle(album.getTitle());
        jpaEntity.setGenre(album.getGenre());
        jpaEntity.setImageUrl(album.getImageUrl());

        List<ArtistJpaEntity> artists = album.getArtistIds().stream()
                .map(artistRepository::getReferenceById)
                .collect(Collectors.toList());
        jpaEntity.setArtists(artists);

        List<TrackJpaEntity> tracks = album.getTracks().stream()
                .map(trackMapper::toJpaEntity)
                .toList();
        jpaEntity.setTrackList(tracks);

        List<ReviewJpaEntity> reviews = album.getReviews().stream()
                .map(review -> {
                    UserJpaEntity user = userRepository.getReferenceById(review.getUserId());
                    return reviewMapper.toJpaEntity(review, jpaEntity, user);
                })
                .toList();

        jpaEntity.setReviews(reviews);

        return jpaEntity;
    }


}

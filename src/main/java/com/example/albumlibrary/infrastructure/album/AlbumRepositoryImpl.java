package com.example.albumlibrary.infrastructure.album;

import com.example.albumlibrary.domain.album.Album;
import com.example.albumlibrary.domain.album.AlbumRepository;
import com.example.albumlibrary.domain.album.Review;
import com.example.albumlibrary.infrastructure.album.mappers.AlbumMapper;
import com.example.albumlibrary.infrastructure.album.mappers.ReviewMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class AlbumRepositoryImpl implements AlbumRepository {

    private final AlbumJpaRepository albumJpaRepository;
    private final AlbumMapper albumMapper;
    private final ReviewMapper reviewMapper;

    public AlbumRepositoryImpl(AlbumJpaRepository albumJpaRepository, AlbumMapper albumMapper, ReviewMapper reviewMapper) {
        this.albumJpaRepository = albumJpaRepository;
        this.albumMapper = albumMapper;
        this.reviewMapper = reviewMapper;
    }

    @Override
    public Album findById(Long id) { //reminder to handle exceptions

        AlbumJpaEntity albumJpaEntity = albumJpaRepository.findById(id).orElse(null);
        return albumMapper.toDomainEntity(albumJpaEntity);
    }

    @Override
    public Album findByTitle(String name) {
        AlbumJpaEntity albumJpaEntity = albumJpaRepository.findByTitle(name);
        return albumMapper.toDomainEntity(albumJpaEntity);
    }

    @Override
    public Album save(Album album) {

        AlbumJpaEntity savedAlbum = albumJpaRepository.save(albumMapper.toJpaEntity(album));

        return albumMapper.toDomainEntity(savedAlbum);
    }

    @Override
    public void deleteById(Long id) {
        albumJpaRepository.deleteById(id);
    }

    @Override
    public List<Album> findRandomAlbums(int howMany) {
        return albumJpaRepository.findRandomAlbums(howMany).stream().map(albumMapper::toDomainEntity).toList();
    }

    @Override
    public List<Review> getLastReviews(Integer limit) {
        return albumJpaRepository.findLastReviews(limit)
                .stream()
                .map(reviewMapper::toDomainEntity)
                .toList();
    }
}

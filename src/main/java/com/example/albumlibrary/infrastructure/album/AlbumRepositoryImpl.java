package com.example.albumlibrary.infrastructure.album;

import com.example.albumlibrary.domain.album.Album;
import com.example.albumlibrary.domain.album.AlbumRepository;
import com.example.albumlibrary.infrastructure.album.mappers.AlbumMapper;

import java.util.List;
import java.util.stream.Collectors;


public class AlbumRepositoryImpl implements AlbumRepository {

    private final AlbumJpaRepository albumJpaRepository;
    private final AlbumMapper albumMapper;

    public AlbumRepositoryImpl(AlbumJpaRepository albumJpaRepository, AlbumMapper albumMapper) {
        this.albumJpaRepository = albumJpaRepository;
        this.albumMapper = albumMapper;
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
    public void save(Album album) {
        albumJpaRepository.save(albumMapper.toJpaEntity(album));
    }

    @Override
    public void deleteById(Long id) {
        albumJpaRepository.deleteById(id);
    }

    @Override
    public List<Album> findRandomAlbums(int howMany) {
        return albumJpaRepository.findRandomAlbums(howMany).stream().map(albumMapper::toDomainEntity).toList();
    }
}

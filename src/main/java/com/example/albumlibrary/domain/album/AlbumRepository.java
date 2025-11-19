package com.example.albumlibrary.domain.album;

import java.util.List;

public interface AlbumRepository {

    Album findById(Long id);
    Album findByTitle(String name);
    Album save(Album album);
    void deleteById(Long id);
    List<Album> findRandomAlbums(int howMany);


    List<Review> getLastReviews(Integer limit);
}

package com.example.albumlibrary.domain.artist;

import java.util.List;

public interface ArtistRepository {

    List<Artist> findByStageName(String name);
    Artist findById(Long id);
    Artist save(Artist artist);
    void update(Artist artist);
    void delete(Long id);

}

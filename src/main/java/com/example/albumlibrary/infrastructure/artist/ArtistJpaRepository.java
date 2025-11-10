package com.example.albumlibrary.infrastructure.artist;

import com.example.albumlibrary.domain.artist.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ArtistJpaRepository extends JpaRepository<ArtistJpaEntity,Long> {


    List<ArtistJpaEntity> findByStageName(String stageName);
}

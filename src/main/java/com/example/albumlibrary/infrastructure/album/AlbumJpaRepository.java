package com.example.albumlibrary.infrastructure.album;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumJpaRepository extends JpaRepository<AlbumJpaEntity, Long> {

    @Query(
            value = "SELECT * FROM album ORDER BY RANDOM() LIMIT :n",
            nativeQuery = true
    )
    List<AlbumJpaEntity> findRandomAlbums(@Param("n") int n);

    AlbumJpaEntity findByTitle(String name);

    @Query("SELECT r FROM ReviewJpaEntity r ORDER BY r.createdAt DESC LIMIT :limit")
    List<ReviewJpaEntity> findLastReviews(@Param("limit") int limit);


}

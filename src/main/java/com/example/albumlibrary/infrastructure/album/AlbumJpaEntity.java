package com.example.albumlibrary.infrastructure.album;

import com.example.albumlibrary.infrastructure.artist.ArtistJpaEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;



@Getter
@Setter
@Entity
@Table(name = "albums")
@NoArgsConstructor
public class AlbumJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long album_id;

    @ManyToMany(mappedBy = "albums", cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH})
    @JsonIgnore
    private List<ArtistJpaEntity> artists;

    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, fetch=FetchType.LAZY)
    private List<ReviewJpaEntity> reviews;

    @ElementCollection
    @CollectionTable(
            name = "album_tracks",
            joinColumns = @JoinColumn(name = "album_id")
    )
    private List<TrackJpaEntity> trackList = new ArrayList<>();

    private String imageUrl;
    private String title;
    private String genre;



}

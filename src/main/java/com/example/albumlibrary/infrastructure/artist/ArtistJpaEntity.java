package com.example.albumlibrary.infrastructure.artist;

import com.example.albumlibrary.infrastructure.album.AlbumJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table
@NoArgsConstructor
public class ArtistJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long artist_id;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            joinColumns = {@JoinColumn(name = "artist_id")},
            inverseJoinColumns = {@JoinColumn(name="album_id")}
    )
    private List<AlbumJpaEntity> albums;

    private String stageName;
    private String firstName;
    private String lastName;
    private String imageUrl;


}

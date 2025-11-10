package com.example.albumlibrary.infrastructure.album;

import jakarta.persistence.*;
import lombok.*;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TrackJpaEntity {

    private String title;
    private String duration;


}

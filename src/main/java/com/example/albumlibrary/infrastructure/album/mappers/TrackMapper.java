package com.example.albumlibrary.infrastructure.album.mappers;

import com.example.albumlibrary.domain.album.Track;
import com.example.albumlibrary.infrastructure.album.TrackJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class TrackMapper {

    public Track toDomainEntity(TrackJpaEntity jpaEntity){

        return Track.of(
                jpaEntity.getTitle(),
                jpaEntity.getDuration()
        );
    }

    public TrackJpaEntity toJpaEntity(Track domainEntity){
        return new TrackJpaEntity(
          domainEntity.getTitle(),
          domainEntity.getDuration()
        );
    }



}

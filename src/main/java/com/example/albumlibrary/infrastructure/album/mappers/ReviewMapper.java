package com.example.albumlibrary.infrastructure.album.mappers;

import com.example.albumlibrary.domain.album.Review;
import com.example.albumlibrary.infrastructure.album.AlbumJpaEntity;
import com.example.albumlibrary.infrastructure.album.ReviewJpaEntity;
import com.example.albumlibrary.infrastructure.user.UserJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public Review toDomainEntity(ReviewJpaEntity jpaEntity){
        return Review.restore(
                jpaEntity.getReview_id(),
                jpaEntity.getUser().getId(),
                jpaEntity.getRating(),
                jpaEntity.getContent(),
                jpaEntity.getCreatedAt()
        );
    }

    public ReviewJpaEntity toJpaEntity(Review review, AlbumJpaEntity album, UserJpaEntity user) {
        ReviewJpaEntity entity = new ReviewJpaEntity();
        entity.setReview_id(review.getReviewId());
        entity.setRating(review.getRating());
        entity.setContent(review.getContent());
        entity.setAlbum(album);
        entity.setUser(user);
        entity.setCreatedAt(review.getCreatedAt());
        return entity;
    }


}

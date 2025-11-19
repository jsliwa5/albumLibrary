package com.example.albumlibrary.application.album;

import com.example.albumlibrary.application.album.results.AlbumResult;
import com.example.albumlibrary.application.album.results.ReviewResult;
import com.example.albumlibrary.domain.album.Album;
import com.example.albumlibrary.domain.album.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumQueryServiceImpl implements AlbumQueryService {

    private final AlbumRepository albumRepository;

    public AlbumQueryServiceImpl(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    @Override
    public AlbumResult getAlbumById(Long id) { //without reviews

        Album searchedAlbum = albumRepository.findById(id);

        if(searchedAlbum == null){
            throw new RuntimeException("Album with given ID not found");
        }

        return new AlbumResult(
                searchedAlbum.getAlbumId(),
                searchedAlbum.getTitle(),
                searchedAlbum.getGenre(),
                searchedAlbum.getImageUrl(),
                searchedAlbum.getArtistIds(),
                searchedAlbum.getTracks()
        );

    }

    @Override
    public List<ReviewResult> getLastReviews(Long albumId, Integer limit) {

        limit = limit > 10 ? 10 : limit;
        var lastReviews = albumRepository.getLastReviews(limit);

        return lastReviews
                .stream()
                .map(r -> {
                    return new ReviewResult(r.getReviewId(), r.getUserId(), r.getRating(), r.getContent(), r.getCreatedAt());
                })
                .toList();
    }
}

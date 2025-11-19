package com.example.albumlibrary.application.album;

import com.example.albumlibrary.application.album.commands.AddReviewCommand;
import com.example.albumlibrary.application.album.commands.CreateAlbumCommand;
import com.example.albumlibrary.application.album.results.AlbumResult;
import com.example.albumlibrary.application.album.results.ReviewResult;
import com.example.albumlibrary.domain.album.Album;
import com.example.albumlibrary.domain.album.AlbumRepository;
import com.example.albumlibrary.domain.album.Review;
import com.example.albumlibrary.domain.user.User;
import com.example.albumlibrary.domain.user.UserRepository;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
public class AlbumCommandServiceImpl implements AlbumCommandService {

    private final AlbumRepository albumRepository;
    private final UserRepository userRepository;

    public AlbumCommandServiceImpl(AlbumRepository albumRepository, UserRepository userRepository) {
        this.albumRepository = albumRepository;
        this.userRepository = userRepository;
    }

    @Override
    public AlbumResult addNewAlbum(CreateAlbumCommand command) {

         Album albumToBeSaved = Album.createNew(
                 command.getTitle(),
                 command.getGenre(),
                 command.getImageUrl(),
                 command.getArtistIds(),
                 command.getTracks()
         );

         Album savedAlbum = albumRepository.save(albumToBeSaved);

         return new AlbumResult(
                 savedAlbum.getAlbumId(),
                 savedAlbum.getTitle(),
                 savedAlbum.getGenre(),
                 savedAlbum.getImageUrl(),
                 savedAlbum.getArtistIds(),
                 savedAlbum.getTracks()
         );
    }

    @Override
    public ReviewResult addNewReview(Long albumId, AddReviewCommand command, String username) {

        var currentUserId = userRepository.findByUsername(username).getUserId();
        var reviewedAlbum = albumRepository.findById(albumId);
        reviewedAlbum.addReview(currentUserId, command.getRating(),  command.getContent());

        var savedReview = albumRepository.save(reviewedAlbum).getReviews().getLast();

        return new ReviewResult(
                savedReview.getUserId(),
                savedReview.getReviewId(),
                savedReview.getRating(),
                savedReview.getContent(),
                savedReview.getCreatedAt()
        );
    }


}

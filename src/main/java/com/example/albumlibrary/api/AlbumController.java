package com.example.albumlibrary.api;

import com.example.albumlibrary.application.album.AlbumCommandService;
import com.example.albumlibrary.application.album.AlbumQueryService;
import com.example.albumlibrary.application.album.commands.AddReviewCommand;
import com.example.albumlibrary.application.album.commands.CreateAlbumCommand;
import com.example.albumlibrary.application.album.results.AlbumResult;
import com.example.albumlibrary.application.album.results.ReviewResult;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;


@RestController
@RequestMapping("/albums")
public class AlbumController {

    private final AlbumCommandService albumCommandService;
    private final AlbumQueryService albumQueryService;

    public AlbumController(AlbumCommandService albumCommandService, AlbumQueryService albumQueryService) {
        this.albumCommandService = albumCommandService;
        this.albumQueryService = albumQueryService;
    }

    @PostMapping
    public AlbumResult addAlbum(@RequestBody CreateAlbumCommand command) {
        return albumCommandService.addNewAlbum(command);
    }

    @GetMapping("/{id}")
    public AlbumResult getAlbumById(@PathVariable Long id) {
        return albumQueryService.getAlbumById(id);
    }

    @PostMapping("/{id}/review")
    public ReviewResult addReviewToAlbum(@PathVariable Long id, @RequestBody AddReviewCommand command, Principal principal) {
        return albumCommandService.addNewReview(id, command, principal.getName());
    }

    @GetMapping("/{id}/lastReviews")
    public List<ReviewResult> getLastReviews(@PathVariable Long id, @RequestParam(defaultValue = "3") Integer limit) {
        return albumQueryService.getLastReviews(id, limit);
    }

}

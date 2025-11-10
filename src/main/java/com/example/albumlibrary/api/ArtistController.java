package com.example.albumlibrary.api;

import com.example.albumlibrary.application.artist.ArtistCommandService;
import com.example.albumlibrary.application.artist.ArtistQueryService;
import com.example.albumlibrary.dtos.AlbumRequestDto;
import com.example.albumlibrary.application.artist.commands.CreateArtistCommand;
import com.example.albumlibrary.application.artist.dto.ArtistResponseDto;
import com.example.albumlibrary.infrastructure.artist.ArtistJpaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/artists")
public class ArtistController {

    private final ArtistQueryService artistQueryService;
    private final ArtistCommandService artistCommandService;

    public ArtistController(ArtistQueryService artistQueryService, ArtistCommandService artistCommandService) {
        this.artistQueryService = artistQueryService;
        this.artistCommandService = artistCommandService;
    }

    @GetMapping("/{id}")
    public ArtistResponseDto getArtistById(@PathVariable Long id){

        return artistQueryService.findByArtistId(id);
    }

    @PostMapping
    public ArtistResponseDto addArtist(@RequestBody CreateArtistCommand artist){
        System.out.println(artist.getStageName());
        return artistCommandService.createNewArtist(artist);
    }


}

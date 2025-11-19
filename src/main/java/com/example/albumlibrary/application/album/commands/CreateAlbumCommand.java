package com.example.albumlibrary.application.album.commands;

import com.example.albumlibrary.domain.album.Track;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class CreateAlbumCommand {

    private List<Long> artistIds;
    private String title;
    private String genre;
    private String imageUrl;
    private List<Track> tracks;

}

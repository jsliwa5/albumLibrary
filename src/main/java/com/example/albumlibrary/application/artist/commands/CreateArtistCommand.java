package com.example.albumlibrary.application.artist.commands;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateArtistCommand {

    private String stageName;
    private String firstName;
    private String lastName;
    private String imageUrl;

}

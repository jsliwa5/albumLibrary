package com.example.albumlibrary.application.auth.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AuthResponseDto {

    private String token;
    private long expiresIn;

}

package com.example.albumlibrary.application.auth.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AuthCommand {
    private String username;
    private String password;
}

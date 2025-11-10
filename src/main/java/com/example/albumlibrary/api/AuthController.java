package com.example.albumlibrary.api;

import com.example.albumlibrary.application.auth.AuthService;
import com.example.albumlibrary.application.auth.commands.AuthCommand;
import com.example.albumlibrary.application.auth.dtos.AuthResponseDto;
import com.example.albumlibrary.security.JwtService;
import org.springframework.web.bind.annotation.*;

@RequestMapping ("/auth")
@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public void register(@RequestBody AuthCommand query){
        authService.register(query);
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody AuthCommand command){
        return authService.login(command);
    }



}

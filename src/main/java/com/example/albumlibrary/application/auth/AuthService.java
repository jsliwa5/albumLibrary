package com.example.albumlibrary.application.auth;

import com.example.albumlibrary.application.auth.commands.AuthCommand;
import com.example.albumlibrary.application.auth.dtos.AuthResponseDto;
import com.example.albumlibrary.domain.user.User;
import com.example.albumlibrary.domain.user.UserRepository;
import com.example.albumlibrary.security.JwtService;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationProvider authenticationProvider;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    public AuthService(AuthenticationProvider authenticationProvider, UserRepository userRepository, PasswordEncoder passwordEncoder, UserDetailsService userDetailsService, JwtService jwtService) {
        this.authenticationProvider = authenticationProvider;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    public void register(AuthCommand command){

        if(userRepository.doesUserExist(command.getUsername())){
            throw new RuntimeException("Username is already taken");
        }
        else{
            User userToBeSaved = User.createNew(command.getUsername());
            String hashedPassword = passwordEncoder.encode(command.getPassword());
            userRepository.save(userToBeSaved, hashedPassword);

        }

    }

    public AuthResponseDto login(AuthCommand command){

        Authentication authentication = authenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken(
                        command.getUsername(),
                        command.getPassword()
                   )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);
        long tokenExpirationTime = jwtService.getExpirationTime();;

        return new AuthResponseDto(token, tokenExpirationTime);


    }
}

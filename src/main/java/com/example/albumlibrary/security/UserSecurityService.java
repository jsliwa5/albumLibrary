package com.example.albumlibrary.security;

import com.example.albumlibrary.dtos.AuthRequestDto;
import com.example.albumlibrary.infrastructure.user.UserJpaEntity;
import com.example.albumlibrary.infrastructure.user.UserJpaRepository;
import com.example.albumlibrary.infrastructure.user.mapper.UserMapper;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserSecurityService implements UserDetailsService {

    private final UserJpaRepository userRepository;
    private final UserMapper userMapper;
    AuthenticationProvider authenticationProvider;

    public UserSecurityService(UserJpaRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserJpaEntity userEntity = userRepository.findByUsername(username);
        //        .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return userMapper.toSecurityDetails(userEntity, List.of("ROLE_USER"));
    }

    public UserJpaEntity authenticate(AuthRequestDto authRequestDto) {
        authenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequestDto.getUsername(),
                        authRequestDto.getPassword()
                )
        );

        return userRepository.findByUsername(authRequestDto.getUsername());
    }
}

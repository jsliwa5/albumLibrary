package com.example.albumlibrary.application.user;

import com.example.albumlibrary.domain.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserQueryServiceImpl implements UserQueryService {

    private final UserRepository userRepository;

    public UserQueryServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean doesUserExist(String username) {
        return userRepository.doesUserExist(username);
    }
}

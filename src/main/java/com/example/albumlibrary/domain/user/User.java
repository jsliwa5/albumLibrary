package com.example.albumlibrary.domain.user;

import lombok.Getter;

@Getter
public class User {

    private Long userId;
    private String username;

    private User(Long userId, String username) {

        if(username.isBlank())
            throw new IllegalArgumentException("User must have username!");

        this.userId = userId;
        this.username = username;
    }

    public static User createNew(String username){
        return new User(null, username);
    }

    public static User restore(Long userId, String username) {
        return new User(userId, username);
    }

    public void updateUsername(String username) {
        this.username = username;
    }

}

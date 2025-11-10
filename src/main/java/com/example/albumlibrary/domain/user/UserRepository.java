package com.example.albumlibrary.domain.user;

public interface UserRepository {

    User findByUsername(String name);
    User findById(Long id);
    User save(User user, String password);
    void delete(Long id);
    boolean doesUserExist(String username);
}

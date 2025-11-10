package com.example.albumlibrary.infrastructure.user;

import com.example.albumlibrary.domain.user.User;
import com.example.albumlibrary.domain.user.UserRepository;
import com.example.albumlibrary.infrastructure.user.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    public UserRepositoryImpl(UserJpaRepository userJpaRepository, UserMapper userMapper) {
        this.userJpaRepository = userJpaRepository;
        this.userMapper = userMapper;
    }

    @Override
    public User findByUsername(String name) {

        UserJpaEntity jpaEntity = userJpaRepository.findByUsername(name);

        return userMapper.toDomainEntity(jpaEntity);
    }

    @Override
    public User findById(Long id) {

        UserJpaEntity jpaEntity = userJpaRepository.findById(id).orElse(null);

        return userMapper.toDomainEntity(jpaEntity);
    }

    @Override
    public User save(User user, String password) {

        UserJpaEntity savedJpaEntity = userJpaRepository.save(
                                            userMapper.toJpaEntity(user, password)
                                        );

        return userMapper.toDomainEntity(savedJpaEntity);
    }

    @Override
    public void delete(Long id) {

        userJpaRepository.deleteById(id);
    }

    @Override
    public boolean doesUserExist(String username) {
        return userJpaRepository.existsByUsername(username);
    }
}

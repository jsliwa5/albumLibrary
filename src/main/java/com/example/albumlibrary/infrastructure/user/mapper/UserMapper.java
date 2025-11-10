package com.example.albumlibrary.infrastructure.user.mapper;

import com.example.albumlibrary.domain.user.User;
import com.example.albumlibrary.infrastructure.user.UserJpaEntity;
import com.example.albumlibrary.security.UserSecurityDetails;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public User toDomainEntity(UserJpaEntity jpaEntity) {

        return User.restore(
                jpaEntity.getId(),
                jpaEntity.getUsername()
        );
    }

    public UserJpaEntity toJpaEntity(User user, String hashedPassword) {
        UserJpaEntity jpaEntity = new UserJpaEntity();

        jpaEntity.setId(user.getUserId());
        jpaEntity.setUsername(user.getUsername());

        if (hashedPassword != null) {
            jpaEntity.setPassword(hashedPassword);
        } else {
            // W przypadku aktualizacji pól (np. username), nie modyfikujemy hasła.
            // Serwis Aplikacji musi załadować istniejące hasło (jeśli jest potrzebne).
        }

        // Relacje (reviews) są ignorowane, są domenową odpowiedzialnością Review

        return jpaEntity;
    }

    public UserSecurityDetails toSecurityDetails(UserJpaEntity jpaEntity, List<String> roles) {
        List<GrantedAuthority> authorities = roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());


        return new UserSecurityDetails(
                jpaEntity.getUsername(),
                jpaEntity.getPassword(),
                authorities
        );
    }

}

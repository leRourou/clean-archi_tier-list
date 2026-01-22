package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.adapter;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.AuthRepository;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.UserEntity;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.mapper.UserEntityMapper;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.repository.UserJpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;


@Service
public class AuthJpaAdapter implements AuthRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserEntityMapper userEntityMapper;

    public AuthJpaAdapter(UserJpaRepository userJpaRepository, UserEntityMapper userEntityMapper) {
        this.userJpaRepository = userJpaRepository;
        this.userEntityMapper = userEntityMapper;
    }

    @Override
    public User createUser(User user) {
        UserEntity userEntity = userEntityMapper.toEntity(user);
        UserEntity userEntitySaved = userJpaRepository.save(userEntity);
        return this.userEntityMapper.toDomain(userEntitySaved);
    }

    @Override
    public User getUserByEmail(String email) {
        UserEntity userEntity = this.userJpaRepository.findFirstByEmail(email);
        if (userEntity == null) return null;
        return this.userEntityMapper.toDomain(userEntity);
    }

    @Override
    public Boolean emailUsed(String email) {
        UserEntity user = this.userJpaRepository.findFirstByEmail(email);
        return user != null;
    }

    @Override
    public Boolean usernameUsed(String username) {
        UserEntity user = this.userJpaRepository.findFirstByUsername(username);
        return user != null;
    }

    @Override
    public User getUserById(UUID id) {
        Optional<UserEntity> userEntity = this.userJpaRepository.findById(id);
        return userEntity.map(this.userEntityMapper::toDomain).orElse(null);
    }
}

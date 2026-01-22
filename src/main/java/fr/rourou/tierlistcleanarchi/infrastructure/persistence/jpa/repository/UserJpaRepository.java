package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.repository;

import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {
    UserEntity findByEmailAndPassword(String email, String password);
    UserEntity findFirstByEmail(String email);
    UserEntity findFirstByUsername(String username);
}

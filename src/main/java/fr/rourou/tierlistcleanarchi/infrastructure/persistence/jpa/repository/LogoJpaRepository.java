package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.repository;

import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.LogoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LogoJpaRepository extends JpaRepository<LogoEntity, UUID> {
}

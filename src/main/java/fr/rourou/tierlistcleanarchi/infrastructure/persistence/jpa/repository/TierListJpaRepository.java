package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.repository;

import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.TierListEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TierListJpaRepository extends JpaRepository<TierListEntity, UUID> {
    Optional<TierListEntity> findByUser_Id(UUID userId);
}
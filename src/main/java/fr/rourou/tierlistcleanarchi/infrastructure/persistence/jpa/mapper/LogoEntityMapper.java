package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.mapper;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.LogoEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogoEntityMapper {
    public Logo toDomain(LogoEntity logoEntity) {
        return new Logo(
                logoEntity.getId(),
                logoEntity.getNom(),
                logoEntity.getSourceImageUrl()
        );
    }

    public List<Logo> toDomainList(List<LogoEntity> logoList) {
        return logoList
                .stream()
                .map(this::toDomain)
                .toList();
    }

    public LogoEntity toEntity(Logo logo) {
        LogoEntity entity = new LogoEntity(
                logo.getNom(),
                logo.getSourceImageUrl()
        );
        entity.setId(logo.getId());
        entity.setStoreImageKey(logo.getSourceImageUrl());
        return entity;
    }

    public List<LogoEntity> toEntityList(List<Logo> logoList) {
        return logoList
                .stream()
                .map(this::toEntity)
                .toList();
    }
}

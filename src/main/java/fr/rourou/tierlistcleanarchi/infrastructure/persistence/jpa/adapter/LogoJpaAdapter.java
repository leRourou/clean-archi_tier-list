package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.adapter;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoRepository;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.LogoEntity;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.mapper.LogoEntityMapper;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.repository.LogoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class LogoJpaAdapter implements LogoRepository {

    private final LogoEntityMapper logoEntityMapper;
    private final LogoJpaRepository logoJpaRepository;

    public LogoJpaAdapter(LogoJpaRepository logoJpaRepository, LogoEntityMapper logoEntityMapper) {
        this.logoJpaRepository = logoJpaRepository;
        this.logoEntityMapper = logoEntityMapper;
    }

    public List<Logo> readAll() {
        final List<LogoEntity> logoEntities = this.logoJpaRepository.findAll();
        return this.logoEntityMapper.toDomainList(logoEntities);
    }

    public void create(Logo logo) {
        final LogoEntity logoEntity = this.logoEntityMapper.toEntity(logo);
        this.logoJpaRepository.save(logoEntity);
    }

    @Override
    public List<Logo> findAllById(List<UUID> ids) {
        final List<LogoEntity> logoEntities = this.logoJpaRepository.findAllById(ids);
        return this.logoEntityMapper.toDomainList(logoEntities);
    }

}

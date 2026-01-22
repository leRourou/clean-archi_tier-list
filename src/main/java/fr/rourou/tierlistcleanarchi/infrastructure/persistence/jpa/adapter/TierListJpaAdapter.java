package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.adapter;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.TierListRepository;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.TierListEntity;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.mapper.TierListEntityMapper;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.repository.TierListJpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TierListJpaAdapter implements TierListRepository {
    private final TierListEntityMapper tierListJpaMapper;
    private final TierListJpaRepository tierListJpaRepository;

    public TierListJpaAdapter(TierListEntityMapper tierListJpaMapper, TierListJpaRepository tierListJpaRepository) {
        this.tierListJpaMapper = tierListJpaMapper;
        this.tierListJpaRepository = tierListJpaRepository;
    }

    @Override
    public void update(TierList tierList) {
        TierListEntity tierListEntity= this.tierListJpaMapper.toEntity(tierList);
        this.tierListJpaRepository.save(tierListEntity);
    }

    @Override
    public void create(TierList tierList) {
        TierListEntity tierListEntity= this.tierListJpaMapper.toEntity(tierList);
        this.tierListJpaRepository.save(tierListEntity);
    }

    @Override
    public TierList read(UUID userId) {
        Optional<TierListEntity> tierListEntity = this.tierListJpaRepository.findByUser_Id(userId);
        return tierListEntity.map(this.tierListJpaMapper::toDomain).orElse(null);
    }
}

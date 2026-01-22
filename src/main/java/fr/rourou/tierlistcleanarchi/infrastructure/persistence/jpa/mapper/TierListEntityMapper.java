package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.mapper;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.tierlist.Tier;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.TierListEntity;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.TierListItemEntity;
import fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity.UserEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TierListEntityMapper {
    private final LogoEntityMapper logoEntityMapper;

    public TierListEntityMapper(LogoEntityMapper logoEntityMapper) {
        this.logoEntityMapper = logoEntityMapper;
    }

    public TierListEntity toEntity(TierList tierList) {
        TierListEntity entity = new TierListEntity();
        entity.setId(tierList.getId());

        List<TierListItemEntity> items = tierList.getTiers().entrySet().stream()
                .flatMap(entry -> entry.getValue().stream()
                        .map(logo -> {
                            TierListItemEntity item = new TierListItemEntity(entry.getKey().name(), logoEntityMapper.toEntity(logo));
                            item.setTierList(entity);
                            return item;
                        }))
                .collect(Collectors.toList());

        entity.setItems(items);
        UserEntity userEntity = new UserEntity();
        userEntity.setId(tierList.getUserId());
        entity.setUser(userEntity);
        return entity;
    }

    public TierList toDomain(TierListEntity entity) {
        Map<Tier, List<Logo>> tiers = entity.getItems().stream()
                .collect(Collectors.groupingBy(
                        item -> Tier.valueOf(item.getTier()),
                        Collectors.mapping(item -> logoEntityMapper.toDomain(item.getLogo()), Collectors.toList())
                ));

        UserEntity user = entity.getUser();
        UUID userId = user != null ? user.getId() : null;
        return new TierList(entity.getId(), userId, tiers);
    }
}

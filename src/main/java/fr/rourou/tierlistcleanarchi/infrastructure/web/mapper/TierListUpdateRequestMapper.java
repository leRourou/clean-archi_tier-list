package fr.rourou.tierlistcleanarchi.infrastructure.web.mapper;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoRepository;
import fr.rourou.tierlistcleanarchi.domain.tierlist.Tier;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.TierListUpdateRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TierListUpdateRequestMapper {

    private final LogoRepository logoRepository;

    public TierListUpdateRequestMapper(LogoRepository logoRepository) {
        this.logoRepository = logoRepository;
    }

    public Map<Tier, List<Logo>> toDomainTiers(TierListUpdateRequest request) {
        Map<String, List<UUID>> requestTiers = request.getTiers();

        return requestTiers.entrySet().stream()
                .collect(Collectors.toMap(
                        entry -> Tier.valueOf(entry.getKey()),
                        entry -> logoRepository.findAllById(entry.getValue())
                ));
    }
}

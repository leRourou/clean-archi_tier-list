package fr.rourou.tierlistcleanarchi.infrastructure.web.mapper;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.LogoResponse;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.TierListResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TierListResponseMapper {
    private final LogoResponseMapper logoResponseMapper;

    public TierListResponseMapper(LogoResponseMapper logoResponseMapper) {
        this.logoResponseMapper = logoResponseMapper;
    }

    public TierListResponse toResponse(TierList tierList) {
        Map<String, List<LogoResponse>> tiersMap = tierList.getTiers().entrySet().stream()
                .collect(Collectors.toMap(
                        entry -> entry.getKey().name(),
                        entry -> entry.getValue().stream()
                                .map(logoResponseMapper::toResponse)
                                .collect(Collectors.toList())
                ));

        return new TierListResponse(tiersMap);
    }

}

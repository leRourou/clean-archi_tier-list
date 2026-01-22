package fr.rourou.tierlistcleanarchi.infrastructure.web.request;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class TierListUpdateRequest {
    private Map<String, List<UUID>> tiers;
}

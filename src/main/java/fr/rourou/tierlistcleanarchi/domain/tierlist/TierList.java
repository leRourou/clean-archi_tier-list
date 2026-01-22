package fr.rourou.tierlistcleanarchi.domain.tierlist;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class TierList {
    private UUID id;
    private UUID userId;
    private Map<Tier, List<Logo>> tiers;

    public TierList(UUID id, UUID userId, Map<Tier, List<Logo>> tiers) {
        this.id = id;
        this.userId = userId;
        this.tiers = tiers;
        for (Tier tier : Tier.values()) {
            this.tiers.computeIfAbsent(tier, k -> new ArrayList<>());
        }
    }

    public static TierList createEmpty() {
        Map<Tier, List<Logo>> emptyTiers = new HashMap<>();
        for (Tier tier : Tier.values()) {
            emptyTiers.put(tier, new ArrayList<>());
        }
        return new TierList(null, null, emptyTiers);
    }
}

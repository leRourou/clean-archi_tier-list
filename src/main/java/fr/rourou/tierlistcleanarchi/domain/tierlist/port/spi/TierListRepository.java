package fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;

import java.util.UUID;

public interface TierListRepository {
    void create(TierList tierList);
    TierList read(UUID userId);
    void update(TierList tierList);
}

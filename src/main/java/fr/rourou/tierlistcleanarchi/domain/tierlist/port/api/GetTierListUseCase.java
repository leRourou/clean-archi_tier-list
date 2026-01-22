package fr.rourou.tierlistcleanarchi.domain.tierlist.port.api;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;

public interface GetTierListUseCase {
    TierList getTierList(User user);
}

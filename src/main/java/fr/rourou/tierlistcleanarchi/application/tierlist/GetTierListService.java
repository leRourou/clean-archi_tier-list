package fr.rourou.tierlistcleanarchi.application.tierlist;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.GetTierListUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.TierListRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTierListService implements GetTierListUseCase {

    private final TierListRepository tierListRepository;

    public GetTierListService(TierListRepository tierListRepository) {
        this.tierListRepository = tierListRepository;
    }

    @Override
    public TierList getTierList(User user) {
        return tierListRepository.read(user.getId());
    }
}

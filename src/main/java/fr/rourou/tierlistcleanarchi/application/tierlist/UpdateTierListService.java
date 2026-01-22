package fr.rourou.tierlistcleanarchi.application.tierlist;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.UpdateTierListUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.TierListRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateTierListService implements UpdateTierListUseCase {

    private final TierListRepository tierListRepository;

    public UpdateTierListService(TierListRepository tierListRepository) {
        this.tierListRepository = tierListRepository;
    }

    @Override
    public void update(TierList tierList) {
        tierListRepository.update(tierList);
    }
}

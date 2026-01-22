package fr.rourou.tierlistcleanarchi.domain.tierlist.port.api;

import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;

public interface GetTierListPdfUseCase {
    String getDocument(TierList tierList);
}

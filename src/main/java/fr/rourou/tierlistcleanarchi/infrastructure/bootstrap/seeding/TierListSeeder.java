package fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.CheckAuthenticationUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.LoginUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.GetAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.Tier;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.GetTierListUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.UpdateTierListUseCase;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TierListSeeder extends Seeder {

    private final LoginUserUseCase loginUserUseCase;
    private final CheckAuthenticationUseCase checkAuthenticationUseCase;
    private final GetAvailableLogosUseCase getAvailableLogosUseCase;
    private final GetTierListUseCase getTierListUseCase;
    private final UpdateTierListUseCase updateTierListUseCase;

    public TierListSeeder(LoginUserUseCase loginUserUseCase, CheckAuthenticationUseCase checkAuthenticationUseCase, GetAvailableLogosUseCase getAvailableLogosUseCase, GetTierListUseCase getTierListUseCase, UpdateTierListUseCase updateTierListUseCase) {
        this.loginUserUseCase = loginUserUseCase;
        this.checkAuthenticationUseCase = checkAuthenticationUseCase;
        this.getAvailableLogosUseCase = getAvailableLogosUseCase;
        this.getTierListUseCase = getTierListUseCase;
        this.updateTierListUseCase = updateTierListUseCase;
    }

    @Override
    public void seed() {
        getLogger().info("Seeding tier list...");
        String email = "axel.rouquette@outlook.fr";
        String password = "LexA3002#";
        String jwt = loginUserUseCase.login(email, password);
        User user = checkAuthenticationUseCase.getCurrentUser(jwt);

        List<Logo> logos = getAvailableLogosUseCase.getAllLogos();
        TierList tierList = getTierListUseCase.getTierList(user);
        Map<Tier, List<Logo>> tiers = new HashMap<>();
        tiers.put(Tier.S, logos);
        tierList.setTiers(tiers);
        updateTierListUseCase.update(tierList);
        getLogger().info("Tier list seeded.");
    }
}

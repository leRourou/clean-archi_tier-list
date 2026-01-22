package fr.rourou.tierlistcleanarchi.infrastructure.bootstrap;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.CheckAuthenticationUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.LoginUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.RegisterUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.AddAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.GetAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.Tier;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.GetTierListUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.UpdateTierListUseCase;
import fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding.LogoSeeder;
import fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding.TierListSeeder;
import fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding.UserSeeder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Order(1)
public class DataSeeder implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataSeeder.class);

    private final UserSeeder userSeeder;
    private final LogoSeeder logoSeeder;
    private final TierListSeeder tierListSeeder;

    public DataSeeder(UserSeeder userSeeder, LogoSeeder logoSeeder, TierListSeeder tierListSeeder) {
        this.userSeeder = userSeeder;
        this.logoSeeder = logoSeeder;
        this.tierListSeeder = tierListSeeder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        logger.info("Starting data seeding for dev profile...");
        userSeeder.seed();
        logoSeeder.seed();
        tierListSeeder.seed();
        logger.info("Data seeding completed.");
    }
}

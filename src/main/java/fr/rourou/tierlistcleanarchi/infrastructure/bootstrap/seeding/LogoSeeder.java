package fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.AddAvailableLogosUseCase;
import org.springframework.stereotype.Service;

@Service
public class LogoSeeder extends Seeder {

    private final AddAvailableLogosUseCase addAvailableLogosUseCase;

    public LogoSeeder(AddAvailableLogosUseCase addAvailableLogosUseCase) {
        this.addAvailableLogosUseCase = addAvailableLogosUseCase;
    }

    @Override
    public void seed() {
        getLogger().info("Seeding logos...");
        addAvailableLogosUseCase.addLogo(new Logo(null, "Facebook", "https://img.logo.dev/facebook.com?token=pk_CvsgOAe5QSStHYJf0T77sw"));
        addAvailableLogosUseCase.addLogo(new Logo(null, "X", "https://img.logo.dev/x.com?token=pk_CvsgOAe5QSStHYJf0T77sw"));
        addAvailableLogosUseCase.addLogo(new Logo(null, "Instagram", "https://img.logo.dev/instagram.com?token=pk_CvsgOAe5QSStHYJf0T77sw"));
        getLogger().info("Logos seeded.");
    }
}

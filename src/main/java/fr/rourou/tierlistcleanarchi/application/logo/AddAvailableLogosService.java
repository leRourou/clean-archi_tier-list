package fr.rourou.tierlistcleanarchi.application.logo;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.application.logo.exception.MaximumLogosReachedException;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.AddAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddAvailableLogosService implements AddAvailableLogosUseCase {

    private final LogoRepository logoRepository;

    public AddAvailableLogosService(LogoRepository logoRepository) {
        this.logoRepository = logoRepository;
    }

    @Override
    public void addLogo(Logo logo) throws MaximumLogosReachedException {
        List<Logo> existingLogos = this.logoRepository.readAll();

        int MAXIMUM_LOGO_COUNT = 10;
        if (existingLogos.size() >= MAXIMUM_LOGO_COUNT) {
            String message = String.format("Le nombre maximum de logos %s est atteint", MAXIMUM_LOGO_COUNT);
            throw new MaximumLogosReachedException(message);
        }

        this.logoRepository.create(logo);
    }
}

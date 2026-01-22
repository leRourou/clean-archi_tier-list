package fr.rourou.tierlistcleanarchi.application.logo;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.GetAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAvailableLogosService implements GetAvailableLogosUseCase {

    private final LogoRepository logoRepository;

    public GetAvailableLogosService(LogoRepository logoRepository) {
        this.logoRepository = logoRepository;
    }

    @Override
    public List<Logo> getAllLogos() {
        return logoRepository.readAll();
    }
}

package fr.rourou.tierlistcleanarchi.application.logo;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.SearchLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoSearchGateway;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchLogosService implements SearchLogosUseCase {

    private final LogoSearchGateway logoSearchGateway;

    public SearchLogosService(LogoSearchGateway logoSearchGateway) {
        this.logoSearchGateway = logoSearchGateway;
    }

    @Override
    public List<Logo> searchLogos(String domain) {
        return this.logoSearchGateway.search(domain);
    }
}

package fr.rourou.tierlistcleanarchi.domain.logo.port.api;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;

import java.util.List;

public interface SearchLogosUseCase {
    List<Logo> searchLogos(String domain);
}

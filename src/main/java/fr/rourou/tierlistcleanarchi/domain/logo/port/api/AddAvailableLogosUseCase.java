package fr.rourou.tierlistcleanarchi.domain.logo.port.api;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.application.logo.exception.MaximumLogosReachedException;

public interface AddAvailableLogosUseCase {
    void addLogo(Logo logo) throws MaximumLogosReachedException;
}

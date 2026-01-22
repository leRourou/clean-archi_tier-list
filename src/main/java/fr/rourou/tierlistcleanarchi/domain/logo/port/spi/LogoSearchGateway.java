package fr.rourou.tierlistcleanarchi.domain.logo.port.spi;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;

import java.util.List;

public interface LogoSearchGateway {
    List<Logo> search(String domain);
}

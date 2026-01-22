package fr.rourou.tierlistcleanarchi.domain.logo.port.spi;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;

import java.util.List;
import java.util.UUID;

public interface LogoRepository {
    void create(Logo logo);
    List<Logo> readAll();
    List<Logo> findAllById(List<UUID> ids);
}

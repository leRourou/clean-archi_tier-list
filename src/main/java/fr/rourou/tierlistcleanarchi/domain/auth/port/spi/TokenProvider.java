package fr.rourou.tierlistcleanarchi.domain.auth.port.spi;

import fr.rourou.tierlistcleanarchi.domain.auth.User;

import java.util.Map;

public interface TokenProvider {
    String generateToken(User user);
    Map<String, String> getValues(String token);
}

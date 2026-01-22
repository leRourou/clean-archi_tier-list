package fr.rourou.tierlistcleanarchi.domain.auth.port.api;

import fr.rourou.tierlistcleanarchi.domain.auth.User;

public interface CheckAuthenticationUseCase {
    User getCurrentUser(String token);
}

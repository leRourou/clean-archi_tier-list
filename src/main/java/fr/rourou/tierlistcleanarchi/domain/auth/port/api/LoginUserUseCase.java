package fr.rourou.tierlistcleanarchi.domain.auth.port.api;

import fr.rourou.tierlistcleanarchi.application.auth.exception.LoginException;

public interface LoginUserUseCase {
    String login(String email, String password) throws LoginException;
}

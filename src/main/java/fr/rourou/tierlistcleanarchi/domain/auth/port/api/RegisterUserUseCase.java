package fr.rourou.tierlistcleanarchi.domain.auth.port.api;

import fr.rourou.tierlistcleanarchi.application.auth.exception.SignUpException;

public interface RegisterUserUseCase {
    void register(String email, String username, String password) throws SignUpException;
}

package fr.rourou.tierlistcleanarchi.domain.auth.port.spi;

import fr.rourou.tierlistcleanarchi.domain.auth.User;

import java.util.UUID;

public interface AuthRepository {
    User createUser(User user);
    User getUserByEmail(String email);
    Boolean emailUsed(String email);
    Boolean usernameUsed(String username);
    User getUserById(UUID id);
}

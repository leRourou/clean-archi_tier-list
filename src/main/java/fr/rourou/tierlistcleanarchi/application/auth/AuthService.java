package fr.rourou.tierlistcleanarchi.application.auth;

import fr.rourou.tierlistcleanarchi.application.auth.exception.LoginException;
import fr.rourou.tierlistcleanarchi.application.auth.exception.SignUpException;
import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.UserRole;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.CheckAuthenticationUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.LoginUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.RegisterUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.AuthRepository;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.PasswordEncoder;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.TokenProvider;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class AuthService implements LoginUserUseCase, CheckAuthenticationUseCase {

    public final AuthRepository authRepository;
    public final PasswordEncoder passwordEncoder;
    public final TokenProvider tokenProvider;

    public AuthService(
            AuthRepository authRepository,
            PasswordEncoder passwordEncoder,
            TokenProvider tokenProvider
    ) {
        this.authRepository = authRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public String login(String email, String password) {
        User user = authRepository.getUserByEmail(email);
        if (user == null) throw new LoginException("Identifiants invalides");

        boolean passwordMatches = passwordEncoder.matches(password, user.getPassword());
        if (!passwordMatches) throw new LoginException("Identifiants invalides");

        return tokenProvider.generateToken(user);
    }

    @Override
    public User getCurrentUser(String token) {
        Map<String, String> tokenValues = tokenProvider.getValues(token);
        String userId = tokenValues.get("id");
        if (userId == null) throw new LoginException("JWT invalide");
        // Ajouter vérification de l'expiration.
        return this.authRepository.getUserById(UUID.fromString(userId));
    }

}

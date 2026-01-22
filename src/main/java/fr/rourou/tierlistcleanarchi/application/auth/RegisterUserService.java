package fr.rourou.tierlistcleanarchi.application.auth;

import fr.rourou.tierlistcleanarchi.application.auth.exception.SignUpException;
import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.UserRole;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.RegisterUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.AuthRepository;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.PasswordEncoder;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.spi.TierListRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class RegisterUserService implements RegisterUserUseCase {
    public final TierListRepository tierListRepository;
    public final AuthRepository authRepository;
    public final PasswordEncoder passwordEncoder;

    public RegisterUserService(
            TierListRepository tierListRepository,
            AuthRepository authRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.tierListRepository = tierListRepository;
        this.authRepository = authRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void register(String email, String username, String password) {
        if (authRepository.emailUsed(email)) {
            throw new SignUpException("Email déjà utilisé");
        }

        if (authRepository.usernameUsed(username)) {
            throw new SignUpException("Nom d'utilisateur déjà utilisé");
        }

        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(null, email, username, encodedPassword, UserRole.USER);
        User createdUser = authRepository.createUser(user);

        createUserTierList(createdUser.getId());
    }

    private void createUserTierList(UUID userId) {
        TierList tierList = TierList.createEmpty();
        tierList.setUserId(userId);
        tierListRepository.create(tierList);
    }
}

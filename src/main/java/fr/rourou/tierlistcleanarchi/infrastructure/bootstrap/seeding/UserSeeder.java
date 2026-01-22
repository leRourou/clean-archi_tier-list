package fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding;

import fr.rourou.tierlistcleanarchi.domain.auth.port.api.LoginUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.RegisterUserUseCase;
import org.springframework.stereotype.Service;

@Service
public class UserSeeder extends Seeder {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;

    public UserSeeder(
            RegisterUserUseCase registerUserUseCase,
            LoginUserUseCase loginUserUseCase
    ) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
    }

    @Override
    public void seed() {
        getLogger().info("Seeding users...");
        String email = "axel.rouquette@outlook.fr";
        String password = "LexA3002#";
        registerUserUseCase.register(email, "Axel", password);
        String jwt = loginUserUseCase.login(email, password);
        getLogger().info("Debug user created. JWT: {}", jwt);
    }
}

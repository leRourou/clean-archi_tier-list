package fr.rourou.tierlistcleanarchi.infrastructure.web.controller;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.CheckAuthenticationUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.LoginUserUseCase;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.RegisterUserUseCase;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.CurrentUserRequest;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.CurrentUserResponse;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.LoginResponse;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.LoginRequest;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.SignUpRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Validated
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "User registration and login")
public class AuthController {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;
    private final CheckAuthenticationUseCase checkAuthenticationUseCase;

    public AuthController(
            RegisterUserUseCase registerUserUseCase,
            LoginUserUseCase loginUserUseCase,
            CheckAuthenticationUseCase checkAuthenticationUseCase
    ) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
        this.checkAuthenticationUseCase = checkAuthenticationUseCase;
    }

    @Operation(summary = "Register a new user account")
    @PostMapping("signup")
    public void signUp(@RequestBody SignUpRequest signUpRequest) {
        registerUserUseCase.register(
                signUpRequest.getEmail(),
                signUpRequest.getUsername(),
                signUpRequest.getPassword()
        );
    }

    @Operation(summary = "Authenticate and receive a JWT token")
    @PostMapping("login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        String jwt = loginUserUseCase.login(loginRequest.getEmail(), loginRequest.getPassword());
        return new LoginResponse(jwt);
    }

    @Operation(summary = "Get current user information from JWT")
    @PostMapping("me")
    public CurrentUserResponse getCurrentUser(@RequestBody CurrentUserRequest currentUserRequest) {
        String jwt = currentUserRequest.jwt();
        User user = checkAuthenticationUseCase.getCurrentUser(jwt);
        return new CurrentUserResponse(
          user.getEmail(), user.getUsername()
        );
    }
}

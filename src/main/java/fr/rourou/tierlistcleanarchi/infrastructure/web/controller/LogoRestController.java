package fr.rourou.tierlistcleanarchi.infrastructure.web.controller;

import fr.rourou.tierlistcleanarchi.application.logo.exception.MaximumLogosReachedException;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.AddAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.domain.logo.port.api.GetAvailableLogosUseCase;
import fr.rourou.tierlistcleanarchi.infrastructure.web.mapper.LogoResponseMapper;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.LogoCreationRequest;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.LogoResponse;
import fr.rourou.tierlistcleanarchi.infrastructure.web.mapper.LogoCreationRequestDTOMapper;
import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/logos/available")
@Tag(name = "Available Logos", description = "Manage the pool of available logos")
public class LogoRestController {

    private final GetAvailableLogosUseCase getAvailableLogosUseCase;
    private final AddAvailableLogosUseCase addAvailableLogosService;
    private final LogoResponseMapper logoResponseMapper;
    private final LogoCreationRequestDTOMapper logoCreationRequestDTOMapper;

    public LogoRestController(
            GetAvailableLogosUseCase getAvailableLogosUseCase, AddAvailableLogosUseCase addAvailableLogosService,
            LogoResponseMapper logoResponseMapper, LogoCreationRequestDTOMapper logoCreationRequestDTOMapper
    ) {
        this.getAvailableLogosUseCase = getAvailableLogosUseCase;
        this.addAvailableLogosService = addAvailableLogosService;
        this.logoResponseMapper = logoResponseMapper;
        this.logoCreationRequestDTOMapper = logoCreationRequestDTOMapper;
    }

    @Operation(summary = "Get all available logos")
    @GetMapping()
    public List<LogoResponse> getAvailableLogos() {
        final List<Logo> logos = getAvailableLogosUseCase.getAllLogos();
        return this.logoResponseMapper.toResponseList(logos);
    }

    @Operation(summary = "Add a new logo to the available pool")
    @ApiResponse(responseCode = "400", description = "Maximum logos limit reached")
    @PostMapping()
    public ResponseEntity<String> createAvailableLogo(@RequestBody LogoCreationRequest logoCreationRequest) {
        final Logo logo = this.logoCreationRequestDTOMapper.toDomain(logoCreationRequest);
        try {
            addAvailableLogosService.addLogo(logo);
            return ResponseEntity.ok().build();
        } catch (MaximumLogosReachedException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}

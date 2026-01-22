package fr.rourou.tierlistcleanarchi.infrastructure.web.controller;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoSearchGateway;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.LogoResponse;
import fr.rourou.tierlistcleanarchi.infrastructure.web.mapper.LogoResponseMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/logos/search")
@Tag(name = "Logo Search", description = "Search logos from external sources")
public class SearchLogoRestController {

    private final LogoSearchGateway logoSearchGateway;
    private final LogoResponseMapper logoResponseMapper;

    public SearchLogoRestController(LogoSearchGateway logoSearchGateway, LogoResponseMapper logoResponseMapper) {
        this.logoSearchGateway = logoSearchGateway;
        this.logoResponseMapper = logoResponseMapper;
    }

    @Operation(summary = "Search logos by domain name")
    @GetMapping()
    public List<LogoResponse> searchLogo(
            @Parameter(description = "Domain name to search logos for")
            @RequestParam(name = "domain", required = true) String domain
    ) {
        final List<Logo> logos = logoSearchGateway.search(domain);
        return this.logoResponseMapper.toResponseList(logos);
    }

}

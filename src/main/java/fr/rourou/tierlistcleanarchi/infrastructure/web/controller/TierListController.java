package fr.rourou.tierlistcleanarchi.infrastructure.web.controller;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.port.api.CheckAuthenticationUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.TierList;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.GetTierListPdfUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.GetTierListUseCase;
import fr.rourou.tierlistcleanarchi.domain.tierlist.port.api.UpdateTierListUseCase;
import fr.rourou.tierlistcleanarchi.infrastructure.web.mapper.TierListResponseMapper;
import fr.rourou.tierlistcleanarchi.infrastructure.web.mapper.TierListUpdateRequestMapper;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.TierListUpdateRequest;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.TierListPDFResponse;
import fr.rourou.tierlistcleanarchi.infrastructure.web.response.TierListResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/api/tierlist")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Tier List", description = "Manage user tier lists")
public class TierListController {

    private final CheckAuthenticationUseCase checkAuthenticationUseCase;
    private final GetTierListUseCase getTierListUseCase;
    private final UpdateTierListUseCase updateTierListUseCase;
    private final TierListResponseMapper tierListResponseMapper;
    private final TierListUpdateRequestMapper tierListUpdateRequestMapper;
    private final GetTierListPdfUseCase getTierListPdfUseCase;

    public TierListController(
            CheckAuthenticationUseCase checkAuthenticationUseCase,
            GetTierListUseCase getTierListUseCase,
            UpdateTierListUseCase updateTierListUseCase,
            TierListResponseMapper tierListResponseMapper,
            TierListUpdateRequestMapper tierListUpdateRequestMapper,
            GetTierListPdfUseCase getTierListPdfUseCase
    ) {
        this.checkAuthenticationUseCase = checkAuthenticationUseCase;
        this.getTierListUseCase = getTierListUseCase;
        this.updateTierListUseCase = updateTierListUseCase;
        this.tierListResponseMapper = tierListResponseMapper;
        this.tierListUpdateRequestMapper = tierListUpdateRequestMapper;
        this.getTierListPdfUseCase = getTierListPdfUseCase;
    }

    @Operation(summary = "Get the authenticated user's tier list")
    @GetMapping
    public TierListResponse getAuthenticatedUserTierList(
            @Parameter(hidden = true) @RequestHeader("Authorization") String authHeader
    ) {
        User user = checkAuthenticationUseCase.getCurrentUser(authHeader.split(" ")[1]);
        TierList tierList = getTierListUseCase.getTierList(user);
        return tierListResponseMapper.toResponse(tierList);
    }

    @Operation(summary = "Update the authenticated user's tier list")
    @PutMapping()
    public TierListResponse updateAuthenticatedUserTierList(
            @Parameter(hidden = true) @RequestHeader("Authorization") String authHeader,
            @RequestBody TierListUpdateRequest request
            ) {
        User user = checkAuthenticationUseCase.getCurrentUser(authHeader.split(" ")[1]);
        TierList tierList = getTierListUseCase.getTierList(user);
        tierList.setTiers(tierListUpdateRequestMapper.toDomainTiers(request));
        updateTierListUseCase.update(tierList);
        return tierListResponseMapper.toResponse(tierList);
    }

    @Operation(summary = "Generate a PDF export of the tier list")
    @GetMapping("pdf")
    public TierListPDFResponse generatePDF(
            @Parameter(hidden = true) @RequestHeader("Authorization") String authHeader
    ) {
        User user = checkAuthenticationUseCase.getCurrentUser(authHeader.split(" ")[1]);
        TierList tierList = getTierListUseCase.getTierList(user);
        return new TierListPDFResponse(getTierListPdfUseCase.getDocument(tierList));
    }
}

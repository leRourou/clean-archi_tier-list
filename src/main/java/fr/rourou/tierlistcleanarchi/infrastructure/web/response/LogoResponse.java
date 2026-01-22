package fr.rourou.tierlistcleanarchi.infrastructure.web.response;

import java.util.UUID;

public record LogoResponse(UUID id, String nom, String imageURL) { }

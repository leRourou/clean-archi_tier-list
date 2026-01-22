package fr.rourou.tierlistcleanarchi.infrastructure.web.mapper;

import fr.rourou.tierlistcleanarchi.infrastructure.web.response.LogoResponse;
import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogoResponseMapper {

    public LogoResponse toResponse(Logo logo) {
        return new LogoResponse(
                logo.getId(),
                logo.getNom(),
                logo.getSourceImageUrl()
        );
    }

    public List<LogoResponse> toResponseList(List<Logo> logoList) {
        return logoList
                .stream()
                .map(this::toResponse)
                .toList();
    }

}

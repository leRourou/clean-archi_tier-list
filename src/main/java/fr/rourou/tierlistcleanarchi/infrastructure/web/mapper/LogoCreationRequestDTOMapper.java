package fr.rourou.tierlistcleanarchi.infrastructure.web.mapper;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.infrastructure.web.request.LogoCreationRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogoCreationRequestDTOMapper {
    public Logo toDomain(LogoCreationRequest logoCreationRequest) {
        return new Logo(
                null,
                logoCreationRequest.nom(),
                logoCreationRequest.imageURL()
        );
    }

    public List<Logo> toDomainList(List<LogoCreationRequest> logoCreationRequestList) {
        return logoCreationRequestList
                .stream()
                .map(this::toDomain)
                .toList();
    }
}

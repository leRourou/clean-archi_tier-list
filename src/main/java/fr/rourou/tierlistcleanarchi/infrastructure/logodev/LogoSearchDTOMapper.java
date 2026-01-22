package fr.rourou.tierlistcleanarchi.infrastructure.logodev;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogoSearchDTOMapper {
    public Logo toDomain(LogoSearchResponseDTO logoSearchResponseDTO) {
        return new Logo(
                null,
                logoSearchResponseDTO.getName(),
                logoSearchResponseDTO.getLogo_url()
        );
    }

    public List<Logo> toDomainList(List<LogoSearchResponseDTO> logoSearchResponseDTOList) {
        return logoSearchResponseDTOList
                .stream()
                .map(this::toDomain)
                .toList();
    }
}

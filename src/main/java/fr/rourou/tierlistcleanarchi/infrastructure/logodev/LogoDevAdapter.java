package fr.rourou.tierlistcleanarchi.infrastructure.logodev;

import fr.rourou.tierlistcleanarchi.domain.logo.Logo;
import fr.rourou.tierlistcleanarchi.domain.logo.port.spi.LogoSearchGateway;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LogoDevAdapter implements LogoSearchGateway {

    private final LogoSearchDTOMapper logoSearchDTOMapper;
    private final LogoDevRepository logoDevRepository;

    public LogoDevAdapter(LogoSearchDTOMapper logoSearchDTOMapper, LogoDevRepository logoDevRepository) {
        this.logoSearchDTOMapper = logoSearchDTOMapper;
        this.logoDevRepository = logoDevRepository;
    }

    @Override
    public List<Logo> search(String domain) {
        List<LogoSearchResponseDTO> logoSearchResponseDTO = this.logoDevRepository.searchLogo(domain);
        return this.logoSearchDTOMapper.toDomainList(logoSearchResponseDTO);
    }
}

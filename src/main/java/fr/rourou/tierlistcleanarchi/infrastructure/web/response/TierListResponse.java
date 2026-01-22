package fr.rourou.tierlistcleanarchi.infrastructure.web.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class TierListResponse {

    @JsonProperty("tiers")
    private Map<String, List<LogoResponse>> tiers;
}
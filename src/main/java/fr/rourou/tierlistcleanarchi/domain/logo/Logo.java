package fr.rourou.tierlistcleanarchi.domain.logo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class Logo {
    private UUID id;
    private String nom;
    private String sourceImageUrl;
}

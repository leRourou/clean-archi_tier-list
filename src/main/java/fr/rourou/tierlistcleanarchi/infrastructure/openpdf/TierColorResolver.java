package fr.rourou.tierlistcleanarchi.infrastructure.openpdf;

import fr.rourou.tierlistcleanarchi.domain.tierlist.Tier;
import org.springframework.stereotype.Component;

import java.awt.Color;

@Component
public class TierColorResolver {

    public Color resolve(Tier tier) {
        String tierName = tier.toString().toUpperCase();

        return switch (tierName.charAt(0)) {
            case 'S' -> new Color(255, 127, 127); // Rouge clair
            case 'A' -> new Color(255, 178, 102); // Orange
            case 'B' -> new Color(255, 223, 128); // Jaune
            case 'C' -> new Color(178, 255, 178); // Vert clair
            case 'D' -> new Color(128, 204, 255); // Bleu clair
            case 'F' -> new Color(200, 200, 200); // Gris
            default -> new Color(240, 240, 240);  // Blanc cassé
        };
    }
}

package fr.rourou.tierlistcleanarchi.domain.tierlist;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
public enum Tier {
    S("Les chefs-d'oeuvre du branding"),
    A("Très bons logos"),
    B("Ça passe"),
    C("Médiocres"),
    D("Les flops visuels");

    private final String displayName;

    Tier(String displayName) {
        this.displayName = displayName;
    }

    public static List<Tier> getAllTiers() {
        return List.of(values());
    }

}
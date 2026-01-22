package fr.rourou.tierlistcleanarchi.infrastructure.logodev;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;


@Getter
@RequiredArgsConstructor
public class LogoSearchResponseDTO {
    @NonNull
    String name;

    @NonNull
    String domain;

    @NonNull
    String logo_url;
}

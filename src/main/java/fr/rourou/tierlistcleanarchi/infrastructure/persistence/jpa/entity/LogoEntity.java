package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="logo")
@Getter
@Setter
public class LogoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NonNull
    private String nom;

    @NonNull
    private String sourceImageUrl;

    private String storeImageKey;
}

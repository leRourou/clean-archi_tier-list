package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="tierlistitem")
@Getter
@Setter
public class TierListItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @NonNull
    String tier;

    @NonNull
    @ManyToOne(cascade = {CascadeType.MERGE})
    @JoinColumn(name = "logo_id")
    LogoEntity logo;

    @ManyToOne
    @JoinColumn(name = "tierlist_id")
    private TierListEntity tierList;
}

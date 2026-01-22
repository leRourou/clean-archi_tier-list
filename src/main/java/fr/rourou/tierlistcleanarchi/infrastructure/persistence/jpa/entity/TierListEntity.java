package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name="tierlist")
@Getter
@Setter
@NoArgsConstructor
public class TierListEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @OneToMany(mappedBy = "tierList", cascade = CascadeType.ALL)
    private List<TierListItemEntity> items;

    private String pdfURL;
}

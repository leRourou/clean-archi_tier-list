package fr.rourou.tierlistcleanarchi.infrastructure.persistence.jpa.entity;


import fr.rourou.tierlistcleanarchi.domain.auth.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="tierlistuser")
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @NonNull
    String username;

    @Email
    @NonNull
    String email;

    @NonNull
    String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 50)
    @NonNull
    UserRole role;

    @OneToOne
    @JoinColumn(name = "tierlist_id")
    TierListEntity tierListEntity;
}

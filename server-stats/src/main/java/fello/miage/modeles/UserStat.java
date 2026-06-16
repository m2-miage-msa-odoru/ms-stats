package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

/** Projection locale d'un utilisateur (alimentée par les événements de ms-user). */
@Document(collection = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStat {

    @Id
    private String email;

    private Integer niveau_expertise;

    private String role;
}

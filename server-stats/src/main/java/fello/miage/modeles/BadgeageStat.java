package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

/** Projection locale d'un badgeage / présence (alimentée par les événements de ms-badge). */
@Document(collection = "badgeages")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BadgeageStat {

    @Id
    private String id;

    private Integer numero_badge;

    private String id_cours;

    private String email_utilisateur;
}

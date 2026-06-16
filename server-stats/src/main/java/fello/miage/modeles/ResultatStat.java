package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

/** Projection locale d'un résultat de compétition (alimentée par les événements de ms-competition). */
@Document(collection = "resultats")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResultatStat {

    @Id
    private String id_resultat;

    private String id_competition;

    private String adherent_email;

    private Integer note;
}

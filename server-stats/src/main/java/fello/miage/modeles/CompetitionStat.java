package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

import java.time.LocalDateTime;

/** Projection locale d'une compétition (alimentée par les événements de ms-competition). */
@Document(collection = "competitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionStat {

    @Id
    private String id_competition;

    private String titre;

    private String niveau_cible;

    private LocalDateTime debut;
}

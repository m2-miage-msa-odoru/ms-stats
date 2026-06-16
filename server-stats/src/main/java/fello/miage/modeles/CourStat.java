package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

import java.time.LocalDateTime;

/** Projection locale d'un cours (alimentée par les événements de ms-cours). */
@Document(collection = "cours")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourStat {

    @Id
    private String id_cour;

    private String titre;

    private String niveau_cible;

    private LocalDateTime debut;
}

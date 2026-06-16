package fello.miage.messaging.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultatCreatedEvent {
    private String id_resultat;
    private String id_competition;
    private String adherent_email;
    private Integer note;
}

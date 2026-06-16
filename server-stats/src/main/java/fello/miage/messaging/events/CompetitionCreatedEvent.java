package fello.miage.messaging.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CompetitionCreatedEvent {
    private String id_competition;
    private String titre;
    private String niveau_cible;
    private LocalDateTime debut;
}

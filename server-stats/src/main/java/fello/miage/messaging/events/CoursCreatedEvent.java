package fello.miage.messaging.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CoursCreatedEvent {
    private String id_cour;
    private String titre;
    private String niveau_cible;
    private LocalDateTime debut;
}

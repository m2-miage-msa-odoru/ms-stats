package fello.miage.messaging.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExpertiseUpdatedEvent {
    private String email;
    private Integer niveau_expertise;
    private Integer new_expertise;
    private LocalDateTime date_mis_ajour;
}

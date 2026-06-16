package fello.miage.messaging.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserRegisteredEvent {
    private String email;
    private String nom;
    private String prenom;
    private Integer niveau_expertise;
    private String role;
    private LocalDateTime dateInscription;
}

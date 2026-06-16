package fello.miage.responses;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoursEleveDTO {

    @Schema(description = "Identifiant du cours")
    private String id_cour;

    private String titre;

    private String niveau_cible;

    private LocalDateTime debut;

    @Schema(description = "true si l'élève était présent (a badgé), false sinon (absent)")
    private boolean present;
}

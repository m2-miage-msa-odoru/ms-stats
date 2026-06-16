package fello.miage.responses;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoursPresenceMoyenneDTO {

    @Schema(description = "Nombre total de cours")
    private Long nombreCours;

    @Schema(description = "Nombre moyen d'élèves présents par cours")
    private Double nombreMoyenPresents;
}

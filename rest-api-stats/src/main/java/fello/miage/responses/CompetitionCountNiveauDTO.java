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
public class CompetitionCountNiveauDTO {

    @Schema(description = "Niveau ciblé")
    private String niveau;

    @Schema(description = "Nombre de compétitions pour ce niveau")
    private Long nombreCompetitions;
}

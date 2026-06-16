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
public class CompetitionEleveDTO {

    @Schema(description = "Identifiant de la compétition")
    private String id_competition;

    private String titre;

    private String niveau_cible;

    private LocalDateTime debut;

    @Schema(description = "Note obtenue par l'élève sur 10")
    private Integer note;
}

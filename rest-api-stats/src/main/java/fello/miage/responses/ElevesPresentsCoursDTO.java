package fello.miage.responses;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElevesPresentsCoursDTO {

    @Schema(description = "Identifiant du cours")
    private String id_cours;

    @Schema(description = "Nombre d'élèves présents")
    private Long nombrePresents;

    @Schema(description = "Liste des emails des élèves présents")
    private List<String> eleves;
}

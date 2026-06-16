package fello.miage.endpoints;

import fello.miage.responses.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/v1/stats")
public interface StatsEndpoint {

    @Operation(description = "Nombre de cours et nombre moyen d'élèves présents par cours")
    @ApiResponse(responseCode = "200", description = "Statistique calculée")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/cours/presence-moyenne")
    CoursPresenceMoyenneDTO coursEtPresenceMoyenne();

    @Operation(description = "Nombre et liste des élèves présents à un cours donné")
    @ApiResponse(responseCode = "200", description = "Statistique calculée")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/cours/{idCours}/presents")
    ElevesPresentsCoursDTO elevesPresentsParCours(@PathVariable("idCours") String idCours);

    @Operation(description = "Liste des cours d'un élève (éventuellement filtrée par période) avec présence/absence")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/eleve/{email}/cours")
    List<CoursEleveDTO> coursDUnEleve(
            @PathVariable("email") String email,
            @RequestParam(value = "debut", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam(value = "fin", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin);

    @Operation(description = "Nombre de compétitions pour un niveau donné")
    @ApiResponse(responseCode = "200", description = "Statistique calculée")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/competitions/count-by-niveau/{niveau}")
    CompetitionCountNiveauDTO nombreCompetitionsParNiveau(@PathVariable("niveau") String niveau);

    @Operation(description = "Liste des compétitions d'un élève (éventuellement filtrée par période) avec résultats")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/eleve/{email}/competitions")
    List<CompetitionEleveDTO> competitionsDUnEleve(
            @PathVariable("email") String email,
            @RequestParam(value = "debut", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam(value = "fin", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin);
}

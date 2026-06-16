package fello.miage.controllers;

import fello.miage.endpoints.StatsEndpoint;
import fello.miage.responses.*;
import fello.miage.services.StatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class StatsController implements StatsEndpoint {

    private final StatsService statsService;

    @Override
    public CoursPresenceMoyenneDTO coursEtPresenceMoyenne() {
        return statsService.coursEtPresenceMoyenne();
    }

    @Override
    public ElevesPresentsCoursDTO elevesPresentsParCours(String idCours) {
        return statsService.elevesPresentsParCours(idCours);
    }

    @Override
    public List<CoursEleveDTO> coursDUnEleve(String email, LocalDateTime debut, LocalDateTime fin) {
        return statsService.coursDUnEleve(email, debut, fin);
    }

    @Override
    public CompetitionCountNiveauDTO nombreCompetitionsParNiveau(String niveau) {
        return statsService.nombreCompetitionsParNiveau(niveau);
    }

    @Override
    public List<CompetitionEleveDTO> competitionsDUnEleve(String email, LocalDateTime debut, LocalDateTime fin) {
        return statsService.competitionsDUnEleve(email, debut, fin);
    }
}

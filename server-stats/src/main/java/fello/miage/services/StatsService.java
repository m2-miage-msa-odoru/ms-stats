package fello.miage.services;

import fello.miage.modeles.*;
import fello.miage.repositories.*;
import fello.miage.responses.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatsService {

    private final UserStatRepository userStatRepository;
    private final CourStatRepository courStatRepository;
    private final CompetitionStatRepository competitionStatRepository;
    private final ResultatStatRepository resultatStatRepository;
    private final BadgeageStatRepository badgeageStatRepository;

    /** 1. Nombre de cours et nombre moyen d'élèves présents par cours. */
    public CoursPresenceMoyenneDTO coursEtPresenceMoyenne() {
        long nombreCours = courStatRepository.count();

        // Couples distincts (cours, élève) = total des présences uniques
        Set<String> presencesUniques = badgeageStatRepository.findAll().stream()
                .filter(b -> b.getId_cours() != null && b.getEmail_utilisateur() != null)
                .map(b -> b.getId_cours() + "||" + b.getEmail_utilisateur())
                .collect(Collectors.toSet());

        double moyenne = (nombreCours == 0) ? 0.0 : (double) presencesUniques.size() / nombreCours;

        return CoursPresenceMoyenneDTO.builder()
                .nombreCours(nombreCours)
                .nombreMoyenPresents(moyenne)
                .build();
    }

    /** 2. Nombre et liste des élèves présents à un cours donné. */
    public ElevesPresentsCoursDTO elevesPresentsParCours(String idCours) {
        List<String> eleves = badgeageStatRepository.findByIdCours(idCours).stream()
                .map(BadgeageStat::getEmail_utilisateur)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

        return ElevesPresentsCoursDTO.builder()
                .id_cours(idCours)
                .nombrePresents((long) eleves.size())
                .eleves(eleves)
                .build();
    }

    /** 3. Liste des cours d'un élève (niveau = son niveau d'expertise), filtrée par période, avec présence/absence. */
    public List<CoursEleveDTO> coursDUnEleve(String email, LocalDateTime debut, LocalDateTime fin) {
        UserStat user = userStatRepository.findById(email).orElse(null);
        if (user == null || user.getNiveau_expertise() == null) {
            return List.of();
        }
        String niveau = String.valueOf(user.getNiveau_expertise());

        Set<String> coursBadges = badgeageStatRepository.findByEmailUtilisateur(email).stream()
                .map(BadgeageStat::getId_cours)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        return courStatRepository.findByNiveauCible(niveau).stream()
                .filter(c -> inPeriod(c.getDebut(), debut, fin))
                .map(c -> CoursEleveDTO.builder()
                        .id_cour(c.getId_cour())
                        .titre(c.getTitre())
                        .niveau_cible(c.getNiveau_cible())
                        .debut(c.getDebut())
                        .present(coursBadges.contains(c.getId_cour()))
                        .build())
                .collect(Collectors.toList());
    }

    /** 4. Nombre de compétitions pour un niveau donné. */
    public CompetitionCountNiveauDTO nombreCompetitionsParNiveau(String niveau) {
        return CompetitionCountNiveauDTO.builder()
                .niveau(niveau)
                .nombreCompetitions(competitionStatRepository.countByNiveauCible(niveau))
                .build();
    }

    /** 5. Liste des compétitions d'un élève (filtrée par période) avec les résultats. */
    public List<CompetitionEleveDTO> competitionsDUnEleve(String email, LocalDateTime debut, LocalDateTime fin) {
        List<CompetitionEleveDTO> resultat = new ArrayList<>();
        for (ResultatStat r : resultatStatRepository.findByAdherentEmail(email)) {
            CompetitionStat comp = competitionStatRepository.findById(r.getId_competition()).orElse(null);
            if (comp == null || !inPeriod(comp.getDebut(), debut, fin)) {
                continue;
            }
            resultat.add(CompetitionEleveDTO.builder()
                    .id_competition(comp.getId_competition())
                    .titre(comp.getTitre())
                    .niveau_cible(comp.getNiveau_cible())
                    .debut(comp.getDebut())
                    .note(r.getNote())
                    .build());
        }
        return resultat;
    }

    /** Filtre de période : inclusif ; aucune borne = pas de filtre. */
    private boolean inPeriod(LocalDateTime date, LocalDateTime debut, LocalDateTime fin) {
        if (debut == null && fin == null) return true;
        if (date == null) return false;
        if (debut != null && date.isBefore(debut)) return false;
        if (fin != null && date.isAfter(fin)) return false;
        return true;
    }
}

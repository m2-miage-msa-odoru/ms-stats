package fello.miage.messaging.consumer;

import fello.miage.messaging.config.RabbitMQConfig;
import fello.miage.messaging.events.*;
import fello.miage.modeles.*;
import fello.miage.repositories.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Consomme les événements métier et alimente le modèle de lecture MongoDB de ms-stats.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class StatsEventConsumer {

    private final UserStatRepository userStatRepository;
    private final CourStatRepository courStatRepository;
    private final CompetitionStatRepository competitionStatRepository;
    private final ResultatStatRepository resultatStatRepository;
    private final BadgeageStatRepository badgeageStatRepository;

    @RabbitListener(queues = RabbitMQConfig.Q_USER_REGISTERED)
    public void onUserRegistered(UserRegisteredEvent event) {
        log.info("[stats] user.registered: {}", event.getEmail());
        userStatRepository.save(UserStat.builder()
                .email(event.getEmail())
                .niveau_expertise(event.getNiveau_expertise())
                .role(event.getRole())
                .build());
    }

    @RabbitListener(queues = RabbitMQConfig.Q_USER_EXPERTISE)
    public void onExpertiseUpdated(ExpertiseUpdatedEvent event) {
        log.info("[stats] user.expertise.updated: {} -> {}", event.getEmail(), event.getNew_expertise());
        UserStat user = userStatRepository.findById(event.getEmail())
                .orElse(UserStat.builder().email(event.getEmail()).build());
        user.setNiveau_expertise(event.getNew_expertise());
        userStatRepository.save(user);
    }

    @RabbitListener(queues = RabbitMQConfig.Q_COURS)
    public void onCoursCreated(CoursCreatedEvent event) {
        log.info("[stats] cours.created: {}", event.getId_cour());
        courStatRepository.save(CourStat.builder()
                .id_cour(event.getId_cour())
                .titre(event.getTitre())
                .niveau_cible(event.getNiveau_cible())
                .debut(event.getDebut())
                .build());
    }

    @RabbitListener(queues = RabbitMQConfig.Q_COMPETITION)
    public void onCompetitionCreated(CompetitionCreatedEvent event) {
        log.info("[stats] competition.created: {}", event.getId_competition());
        competitionStatRepository.save(CompetitionStat.builder()
                .id_competition(event.getId_competition())
                .titre(event.getTitre())
                .niveau_cible(event.getNiveau_cible())
                .debut(event.getDebut())
                .build());
    }

    @RabbitListener(queues = RabbitMQConfig.Q_RESULTAT)
    public void onResultatCreated(ResultatCreatedEvent event) {
        log.info("[stats] resultat.created: {}", event.getId_resultat());
        resultatStatRepository.save(ResultatStat.builder()
                .id_resultat(event.getId_resultat())
                .id_competition(event.getId_competition())
                .adherent_email(event.getAdherent_email())
                .note(event.getNote())
                .build());
    }

    @RabbitListener(queues = RabbitMQConfig.Q_BADGEAGE)
    public void onBadgeageCreated(BadgeageCreatedEvent event) {
        log.info("[stats] badgeage.created: badge {} / cours {}", event.getNumero_badge(), event.getId_cours());
        badgeageStatRepository.save(BadgeageStat.builder()
                .numero_badge(event.getNumero_badge())
                .id_cours(event.getId_cours())
                .email_utilisateur(event.getEmail_utilisateur())
                .build());
    }
}

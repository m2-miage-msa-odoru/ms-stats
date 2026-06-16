package fello.miage.repositories;

import fello.miage.modeles.BadgeageStat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BadgeageStatRepository extends MongoRepository<BadgeageStat, String> {

    @Query("{ 'id_cours' : ?0 }")
    List<BadgeageStat> findByIdCours(String idCours);

    @Query("{ 'email_utilisateur' : ?0 }")
    List<BadgeageStat> findByEmailUtilisateur(String email);
}

package fello.miage.repositories;

import fello.miage.modeles.CompetitionStat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompetitionStatRepository extends MongoRepository<CompetitionStat, String> {

    @Query("{ 'niveau_cible' : ?0 }")
    List<CompetitionStat> findByNiveauCible(String niveau);

    @Query(value = "{ 'niveau_cible' : ?0 }", count = true)
    long countByNiveauCible(String niveau);
}

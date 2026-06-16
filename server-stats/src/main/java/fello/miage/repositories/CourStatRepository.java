package fello.miage.repositories;

import fello.miage.modeles.CourStat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourStatRepository extends MongoRepository<CourStat, String> {

    @Query("{ 'niveau_cible' : ?0 }")
    List<CourStat> findByNiveauCible(String niveau);
}

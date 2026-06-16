package fello.miage.repositories;

import fello.miage.modeles.ResultatStat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultatStatRepository extends MongoRepository<ResultatStat, String> {

    @Query("{ 'adherent_email' : ?0 }")
    List<ResultatStat> findByAdherentEmail(String email);
}

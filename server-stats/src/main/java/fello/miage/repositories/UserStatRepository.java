package fello.miage.repositories;

import fello.miage.modeles.UserStat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserStatRepository extends MongoRepository<UserStat, String> {
}

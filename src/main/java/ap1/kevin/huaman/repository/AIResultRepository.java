package ap1.kevin.huaman.repository;

import ap1.kevin.huaman.model.AIResult;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AIResultRepository extends ReactiveMongoRepository<AIResult, String> {
}
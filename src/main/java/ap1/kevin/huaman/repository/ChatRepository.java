package ap1.kevin.huaman.repository;

import ap1.kevin.huaman.model.ChatResult;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRepository extends ReactiveMongoRepository<ChatResult, String> {
}
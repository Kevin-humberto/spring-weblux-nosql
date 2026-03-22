package ap1.kevin.huaman.repository;

import ap1.kevin.huaman.model.Customer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CustomerRepository extends ReactiveMongoRepository<Customer, String> {
    
}

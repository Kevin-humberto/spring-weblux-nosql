package ap1.kevin.huaman.repository;

import ap1.kevin.huaman.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    
}

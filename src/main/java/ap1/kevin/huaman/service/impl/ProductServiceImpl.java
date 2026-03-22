package ap1.kevin.huaman.service.impl;

import ap1.kevin.huaman.model.Product;
import ap1.kevin.huaman.repository.ProductRepository;
import ap1.kevin.huaman.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Flux<Product> findAll() {
        log.info("Listando productos");
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> findById(String id) {
        log.info("Buscando producto por ID");
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        log.info("Registrando producto: " + product);
        product.setState("A");
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> update(Product product) {
        log.info("Actualizando producto: " + product);
        product.setState("A");
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> deleteLogic(String id) {
        log.info("Eliminado lógico del producto con ID: " + id);
        return productRepository.findById(id)
                .flatMap(product -> {
                    product.setState("I");
                    return productRepository.save(product);
                });
    }

    @Override
    public Mono<Product> restoreLogic(String id) {
        log.info("Restaurando producto con ID: " + id);
        return productRepository.findById(id)
                .flatMap(product -> {
                    product.setState("A");
                    return productRepository.save(product);
                });
    }
}
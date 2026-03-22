package ap1.kevin.huaman.rest;

import ap1.kevin.huaman.model.Product;
import ap1.kevin.huaman.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/v1/api/product")
public class ProductRest {

    private final ProductService productService;

    @Autowired
    public ProductRest(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Flux<Product> findAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Product> findById(@PathVariable String id) {
        return productService.findById(id);
    }

    @PostMapping("/save")
    public Mono<Product> save(@RequestBody Product product) {
        return productService.save(product);
    }

    @PutMapping("/update")
    public Mono<Product> update(@RequestBody Product product) {
        return productService.update(product);
    }

    @PatchMapping("/delete/{id}")
    public Mono<Product> deleteLogic(@PathVariable String id) {
        return productService.deleteLogic(id);
    }

    @PatchMapping("/restore/{id}")
    public Mono<Product> restoreLogic(@PathVariable String id) {
        return productService.restoreLogic(id);
    }
}
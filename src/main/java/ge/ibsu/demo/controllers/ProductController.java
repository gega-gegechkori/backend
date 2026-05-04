package ge.ibsu.demo.controllers;

import ge.ibsu.demo.dto.ProductStats;
import ge.ibsu.demo.entities.Product;
import ge.ibsu.demo.repositories.ProductRepository;
import ge.ibsu.demo.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.save(product);
    }

    @GetMapping("/stats")
    public List<ProductStats> getStats() {
        return productService.getStats();
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return productService.save(product);
    }
}

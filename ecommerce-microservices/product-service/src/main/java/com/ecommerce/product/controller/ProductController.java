package com.ecommerce.product.controller;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repository;
    public ProductController(ProductRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(product));
    }

    @GetMapping
    public List<Product> findAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found: " + id));
    }

    @PostMapping("/{id}/reserve")
    @Transactional
    public Product reserveStock(@PathVariable Long id, @RequestParam Integer quantity) {
        Product product = findById(id);
        if (quantity == null || quantity <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be positive");
        if (product.getStockQuantity() < quantity) throw new ResponseStatusException(HttpStatus.CONFLICT, "Insufficient stock");
        product.setStockQuantity(product.getStockQuantity() - quantity);
        return repository.save(product);
    }

    @PostMapping("/{id}/release")
    @Transactional
    public Product releaseStock(@PathVariable Long id, @RequestParam Integer quantity) {
        Product product = findById(id);
        product.setStockQuantity(product.getStockQuantity() + quantity);
        return repository.save(product);
    }
}

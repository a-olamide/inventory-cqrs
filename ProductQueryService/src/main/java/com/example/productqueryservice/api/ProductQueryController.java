package com.example.productqueryservice.api;

import com.example.productqueryservice.readmodel.ProductView;
import com.example.productqueryservice.repo.ProductViewRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductQueryController {
    private final ProductViewRepo repo;
    public ProductQueryController(ProductViewRepo repo){ this.repo=repo; }

    @GetMapping
    public List<ProductView> all(){ return repo.findAll(); }
    @GetMapping("/{productNumber}")
    public ResponseEntity<ProductView> one(@PathVariable("productNumber") String productNumber) {
        return repo.findById(productNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

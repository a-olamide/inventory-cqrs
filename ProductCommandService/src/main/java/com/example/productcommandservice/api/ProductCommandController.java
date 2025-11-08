package com.example.productcommandservice.api;

import com.example.productcommandservice.domain.Product;
import com.example.productcommandservice.messaging.ProductEventPublisher;
import com.example.productcommandservice.repo.ProductRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import shared.events.product.ProductCreated;
import shared.events.product.ProductDeleted;
import shared.events.product.ProductUpdated;

@RestController
@RequestMapping("/api/products")
public class ProductCommandController {
    private final ProductRepo repo;
    private final ProductEventPublisher pub;
    public ProductCommandController(ProductRepo repo, ProductEventPublisher pub)
    {
        this.repo=repo;
        this.pub=pub;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Product p){
        repo.save(p);
        pub.publish(new ProductCreated(p.productNumber(), p.name(), p.price()));
        return ResponseEntity.accepted().build();
    }

    @PutMapping("/{productNumber}")
    public ResponseEntity<Void> update(@PathVariable String productNumber, @RequestBody Product p){
        var toSave = new Product(productNumber, p.name(), p.price());
        repo.save(toSave);
        pub.publish(new ProductUpdated(productNumber, p.name(), p.price()));
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{productNumber}")
    public ResponseEntity<Void> delete(@PathVariable String productNumber){
        repo.deleteById(productNumber);
        pub.publish(new ProductDeleted(productNumber));
        return ResponseEntity.accepted().build();
    }
}

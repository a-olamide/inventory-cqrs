package com.example.productcommandservice.repo;

import com.example.productcommandservice.domain.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepo extends MongoRepository<Product, String> {}


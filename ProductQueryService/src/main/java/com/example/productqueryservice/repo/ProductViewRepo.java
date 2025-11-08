package com.example.productqueryservice.repo;

import com.example.productqueryservice.readmodel.ProductView;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductViewRepo extends MongoRepository<ProductView, String> {}


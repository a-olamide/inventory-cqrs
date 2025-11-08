package com.example.stockcommandservice.repo;

import com.example.stockcommandservice.domain.Stock;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StockRepo extends MongoRepository<Stock, String> {}


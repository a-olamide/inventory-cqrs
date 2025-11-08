package com.example.productqueryservice.readmodel;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document("product_views") // own collection for the query model
public record ProductView(
        @Id String productNumber,
        String name,
        BigDecimal price,
        int numberInStock
) {}

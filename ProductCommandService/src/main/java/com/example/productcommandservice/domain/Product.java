package com.example.productcommandservice.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document("products") // own collection
public record Product(
        @Id String productNumber,
        String name,
        BigDecimal price
) {}

package com.example.stockcommandservice.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("stocks") // own collection
public record Stock(@Id String productNumber, int quantity) {}

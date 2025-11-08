package com.example.productcommandservice.messaging;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import shared.events.product.ProductEvent;

@Service
public class ProductEventPublisher {
    private final KafkaTemplate<String, Object> kafka;
    public ProductEventPublisher(KafkaTemplate<String, Object> kafka)
    {
        this.kafka = kafka;
    }
    public void publish(Object evt)
    {
        kafka.send("product-events", evt);
    }
}

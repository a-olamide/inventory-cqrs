package com.example.stockcommandservice.messaging;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import shared.events.stock.StockEvent;

@Service
public class StockEventPublisher {
    private final KafkaTemplate<String, Object> kafka;
    public StockEventPublisher(KafkaTemplate<String, Object> kafka){ this.kafka=kafka; }
    public void publish(StockEvent e){ kafka.send("stock-events", e); }
}

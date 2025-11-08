package com.example.productqueryservice.projector;

import com.example.productqueryservice.readmodel.ProductView;
import com.example.productqueryservice.repo.ProductViewRepo;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import shared.events.product.ProductCreated;
import shared.events.product.ProductDeleted;
import shared.events.product.ProductEvent;
import shared.events.product.ProductUpdated;
import shared.events.stock.StockDeleted;
import shared.events.stock.StockEvent;
import shared.events.stock.StockUpserted;

import java.util.function.Function;

@Service
public class ProductViewProjector {
    private final ProductViewRepo repo;
    public ProductViewProjector(ProductViewRepo repo)
    {
        this.repo=repo;
    }

    @KafkaListener(topics = "product-events", groupId = "product-query", containerFactory = "kafkaJsonFactory")
    public void onProductEvent(ProductEvent evt){
        if (evt instanceof ProductCreated e)
            upsert(e.productNumber(), v -> new ProductView(e.productNumber(), e.name(), e.price(), v==null?0:v.numberInStock()));
        else if (evt instanceof ProductUpdated e)
            upsert(e.productNumber(), v -> new ProductView(e.productNumber(), e.name(), e.price(), v==null?0:v.numberInStock()));
        else if (evt instanceof ProductDeleted e)
            repo.deleteById(e.productNumber());
    }

    @KafkaListener(topics = "stock-events", groupId = "product-query", containerFactory = "kafkaJsonFactory")
    public void onStockEvent(StockEvent evt){
        if (evt instanceof StockUpserted e)
            upsert(e.productNumber(), v -> new ProductView(e.productNumber(), v==null?null:v.name(), v==null?null:v.price(), e.quantity()));
        else if (evt instanceof StockDeleted e)
            upsert(e.productNumber(), v -> new ProductView(e.productNumber(), v==null?null:v.name(), v==null?null:v.price(), 0));
    }

    private void upsert(String id, Function<ProductView, ProductView> fn){
        var current = repo.findById(id).orElse(null);
        var next = fn.apply(current);
        if (next != null) repo.save(next);
    }
}

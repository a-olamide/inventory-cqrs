package com.example.stockcommandservice.api;

import com.example.stockcommandservice.domain.Stock;
import com.example.stockcommandservice.messaging.StockEventPublisher;
import com.example.stockcommandservice.repo.StockRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import shared.events.stock.StockDeleted;
import shared.events.stock.StockUpserted;

@RestController
@RequestMapping("/api/stock")
public class StockCommandController {
    private final StockRepo repo; private final StockEventPublisher pub;
    public StockCommandController(StockRepo repo, StockEventPublisher pub){ this.repo=repo; this.pub=pub; }

    @PostMapping
    public ResponseEntity<Void> upsert(@RequestBody Stock s){
        repo.save(s); pub.publish(new StockUpserted(s.productNumber(), s.quantity())); return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{productNumber}")
    public ResponseEntity<Void> delete(@PathVariable String productNumber){
        repo.deleteById(productNumber); pub.publish(new StockDeleted(productNumber)); return ResponseEntity.accepted().build();
    }
}

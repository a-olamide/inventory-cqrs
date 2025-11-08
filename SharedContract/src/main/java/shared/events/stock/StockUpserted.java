package shared.events.stock;

public record StockUpserted(String productNumber, int quantity) implements StockEvent {}


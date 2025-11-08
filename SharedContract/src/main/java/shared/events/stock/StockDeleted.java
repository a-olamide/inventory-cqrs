package shared.events.stock;

public record StockDeleted(String productNumber) implements StockEvent {}


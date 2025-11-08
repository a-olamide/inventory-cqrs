package shared.events.stock;

public sealed interface StockEvent permits StockUpserted, StockDeleted {}


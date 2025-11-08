package shared.events.product;

public record ProductDeleted(String productNumber) implements ProductEvent {}


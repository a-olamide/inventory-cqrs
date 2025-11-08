package shared.events.product;

import java.math.BigDecimal;

public record ProductCreated(String productNumber, String name, BigDecimal price) implements ProductEvent {}


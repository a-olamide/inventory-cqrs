package shared.events.product;

import java.math.BigDecimal;

public record ProductUpdated(String productNumber, String name, BigDecimal price) implements ProductEvent {}


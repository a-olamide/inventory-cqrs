package shared.events.product;

public sealed interface ProductEvent permits ProductCreated, ProductUpdated, ProductDeleted {}


package kz.kbtu.sis3.model;

public record OrderCreatedEvent(Long orderId, String product, double amount) {
}

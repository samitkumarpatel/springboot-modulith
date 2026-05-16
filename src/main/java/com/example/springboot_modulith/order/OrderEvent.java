package com.example.springboot_modulith.order;

import java.time.Instant;

public record OrderEvent(OrderStatus status, Order order, Instant timestamp) {
    public OrderEvent( OrderStatus status, Order order) {
        this(status, order, Instant.now());
    }
}

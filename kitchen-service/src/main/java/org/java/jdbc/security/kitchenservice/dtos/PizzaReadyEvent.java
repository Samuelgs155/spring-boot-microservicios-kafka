package org.java.jdbc.security.kitchenservice.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record PizzaReadyEvent(
        UUID orderId,
        String status,
        LocalDateTime readyAt
) {
}
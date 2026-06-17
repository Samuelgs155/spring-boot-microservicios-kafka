package org.java.jdbc.security.kitchenservice.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record PizzaOrderEvent(
        UUID id,
        String customerName,
        String address,
        String status,
        LocalDateTime createdAt
) {
}

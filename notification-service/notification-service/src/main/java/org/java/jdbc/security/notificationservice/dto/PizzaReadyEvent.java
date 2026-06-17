package org.java.jdbc.security.notificationservice.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record PizzaReadyEvent(
        UUID orderId,
        String status,
        LocalDateTime readyAt
) {
}

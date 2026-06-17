package org.java.jdbc.security.apporders.entities.requests;

public record OrderItem(
        String pizzaName,
        String size,
        Integer quantity
) {}

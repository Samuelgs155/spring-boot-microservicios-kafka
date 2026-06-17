package org.java.jdbc.security.apporders.entities.requests;
import java.util.List;

public record OrderRequest(
        String customerName,
        String address,
        List<OrderItem> items
) {}

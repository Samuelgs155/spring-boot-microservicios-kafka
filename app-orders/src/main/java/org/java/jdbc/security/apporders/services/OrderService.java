package org.java.jdbc.security.apporders.services;

import org.java.jdbc.security.apporders.entities.PizzaOrder;
import org.java.jdbc.security.apporders.entities.requests.OrderRequest;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    public PizzaOrder createOrder(OrderRequest request);
    public PizzaOrder getOrder(UUID id);
    public List<PizzaOrder> getOrders();
}

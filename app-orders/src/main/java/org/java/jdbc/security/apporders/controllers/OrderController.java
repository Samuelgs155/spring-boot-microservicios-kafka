package org.java.jdbc.security.apporders.controllers;

import lombok.AllArgsConstructor;
import org.java.jdbc.security.apporders.entities.PizzaOrder;
import org.java.jdbc.security.apporders.entities.requests.OrderRequest;
import org.java.jdbc.security.apporders.services.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public PizzaOrder createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/{id}")
    public PizzaOrder getOrder(@PathVariable UUID id) {
        return orderService.getOrder(id);
    }

    @GetMapping
    public List<PizzaOrder> getOrders() {
        return orderService.getOrders();
    }
}

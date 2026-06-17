package org.java.jdbc.security.apporders.services.impl;

import org.java.jdbc.security.apporders.entities.OrderStatus;
import org.java.jdbc.security.apporders.entities.PizzaOrder;
import org.java.jdbc.security.apporders.entities.requests.OrderRequest;
import org.java.jdbc.security.apporders.repositories.PizzaOrderRepository;
import org.java.jdbc.security.apporders.services.OrderService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private final PizzaOrderRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderServiceImpl(
            PizzaOrderRepository repository,
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper
    ) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public PizzaOrder createOrder(OrderRequest request) {
        PizzaOrder order = new PizzaOrder();
        order.setCustomerName(request.customerName());
        order.setAddress(request.address());
        order.setStatus(OrderStatus.RECEIVED);
        order.setCreatedAt(LocalDateTime.now());

        PizzaOrder saved = repository.save(order);

        try {
            String event = objectMapper.writeValueAsString(saved);
            kafkaTemplate.send("pizza-orders", saved.getId().toString(), event);
        } catch (Exception e) {
            throw new RuntimeException("Error publishing order event", e);
        }

        return saved;
    }

    @Override
    public PizzaOrder getOrder(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<PizzaOrder> getOrders() {
        return repository.findAll();
    }
}

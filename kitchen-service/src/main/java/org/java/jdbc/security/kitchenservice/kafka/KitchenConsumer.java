package org.java.jdbc.security.kitchenservice.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.java.jdbc.security.kitchenservice.dtos.PizzaOrderEvent;
import org.java.jdbc.security.kitchenservice.dtos.PizzaReadyEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class KitchenConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public KitchenConsumer(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }


    @KafkaListener(topics = "pizza-orders", groupId = "kitchen-service")
    public void consume(String message) {
        try {
            PizzaOrderEvent order = objectMapper.readValue(message, PizzaOrderEvent.class);

            System.out.println("Pedido recibido en cocina:");
            System.out.println(order);

            PizzaReadyEvent readyEvent = new PizzaReadyEvent(
                    order.id(),
                    "READY",
                    LocalDateTime.now()
            );

            String eventAsJson = objectMapper.writeValueAsString(readyEvent);

            kafkaTemplate.send(
                    "pizza-ready",
                    order.id().toString(),
                    eventAsJson
            );

            System.out.println("Pedido preparado y enviado a pizza-ready");

        } catch (Exception e) {
            throw new RuntimeException("Error processing pizza order event", e);
        }
    }
}

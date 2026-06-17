package org.java.jdbc.security.notificationservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.java.jdbc.security.notificationservice.dto.PizzaReadyEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PizzaReadyConsumer {

    private final ObjectMapper objectMapper;
    private final SmsService smsService;

    @KafkaListener(topics = "pizza-ready", groupId = "notification-service")
    public void consume(String message) {
        try {
            PizzaReadyEvent event = objectMapper.readValue(message, PizzaReadyEvent.class);

            String smsMessage = "Tu pizza ya está lista. Pedido: " + event.orderId();

            smsService.sendSms("+34600000000", smsMessage);

        } catch (Exception e) {
            throw new RuntimeException("Error processing pizza ready event", e);
        }
    }
}

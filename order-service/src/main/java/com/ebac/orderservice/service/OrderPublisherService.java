package com.ebac.orderservice.service;

import com.ebac.orderservice.model.OrderEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class OrderPublisherService {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderPublisherService.class);
    private static final String TOPIC_NAME = "pedidos";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private final List<OrderEvent> generatedOrders = new CopyOnWriteArrayList<>();

    public OrderPublisherService(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public OrderEvent createOrder(Map<String, Object> payload) {
        Map<String, Object> safePayload = payload == null ? new LinkedHashMap<>() : new LinkedHashMap<>(payload);

        String id = safePayload.containsKey("id")
                ? String.valueOf(safePayload.remove("id"))
                : UUID.randomUUID().toString();

        String status = safePayload.containsKey("status")
                ? String.valueOf(safePayload.remove("status"))
                : "CREATED";

        OrderEvent orderEvent = new OrderEvent(
                id,
                Instant.now(),
                "order-service",
                status,
                safePayload
        );

        try {
            String message = objectMapper.writeValueAsString(orderEvent);
            kafkaTemplate.send(TOPIC_NAME, id, message);
            generatedOrders.add(orderEvent);
            LOGGER.info("Pedido enviado ao Kafka. id={} topic={}", id, TOPIC_NAME);
            return orderEvent;
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Erro ao serializar pedido para envio ao Kafka", exception);
        }
    }

    public List<OrderEvent> listOrders() {
        return generatedOrders;
    }

    public long countOrders() {
        return generatedOrders.size();
    }
}

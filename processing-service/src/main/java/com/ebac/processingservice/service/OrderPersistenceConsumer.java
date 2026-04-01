package com.ebac.processingservice.service;

import com.ebac.processingservice.model.OrderEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class OrderPersistenceConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderPersistenceConsumer.class);

    private final ObjectMapper objectMapper;
    private final MongoTemplate mongoTemplate;

    public OrderPersistenceConsumer(ObjectMapper objectMapper, MongoTemplate mongoTemplate) {
        this.objectMapper = objectMapper;
        this.mongoTemplate = mongoTemplate;
    }

    @KafkaListener(topics = "pedidos", groupId = "processing-group")
    public void consume(String message) {
        try {
            OrderEvent event = objectMapper.readValue(message, OrderEvent.class);
            Document document = Document.parse(message);
            document.put("_id", event.getId());
            document.put("processedAt", Instant.now().toString());
            document.put("consumerService", "processing-service");

            mongoTemplate.save(document, "orders");
            LOGGER.info("Pedido persistido no MongoDB. id={}", event.getId());
        } catch (Exception exception) {
            LOGGER.error("Erro ao processar mensagem do Kafka: {}", message, exception);
        }
    }
}

package com.ebac.printservice.service;

import com.ebac.printservice.model.OrderEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class PrintOrderConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(PrintOrderConsumer.class);

    private final ObjectMapper objectMapper;
    private final List<OrderEvent> printedOrders = new CopyOnWriteArrayList<>();

    public PrintOrderConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "pedidos", groupId = "print-group")
    public void consume(String message) {
        try {
            OrderEvent event = objectMapper.readValue(message, OrderEvent.class);
            printedOrders.add(event);
            LOGGER.info("Print-service processou pedido -> id={}, status={}, data={}",
                    event.getId(),
                    event.getStatus(),
                    event.getData());
        } catch (Exception exception) {
            LOGGER.error("Erro ao imprimir pedido recebido do Kafka: {}", message, exception);
        }
    }

    public List<OrderEvent> listPrintedOrders() {
        return printedOrders;
    }

    public long countPrintedOrders() {
        return printedOrders.size();
    }
}

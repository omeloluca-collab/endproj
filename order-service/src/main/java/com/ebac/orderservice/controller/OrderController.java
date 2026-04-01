package com.ebac.orderservice.controller;

import com.ebac.orderservice.model.OrderEvent;
import com.ebac.orderservice.service.OrderPublisherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderPublisherService orderPublisherService;

    public OrderController(OrderPublisherService orderPublisherService) {
        this.orderPublisherService = orderPublisherService;
    }

    @PostMapping
    public ResponseEntity<OrderEvent> createOrder(@RequestBody(required = false) Map<String, Object> payload) {
        OrderEvent createdOrder = orderPublisherService.createOrder(payload);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    @GetMapping
    public List<OrderEvent> listOrders() {
        return orderPublisherService.listOrders();
    }

    @GetMapping("/count")
    public Map<String, Long> countOrders() {
        return Map.of("total", orderPublisherService.countOrders());
    }
}

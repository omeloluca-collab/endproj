package com.ebac.processingservice.controller;

import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class PersistedOrderController {

    private final MongoTemplate mongoTemplate;

    public PersistedOrderController(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @GetMapping("/persisted")
    public List<Document> listPersistedOrders() {
        return mongoTemplate.findAll(Document.class, "orders");
    }

    @GetMapping("/persisted/count")
    public Map<String, Long> countPersistedOrders() {
        return Map.of("total", mongoTemplate.getCollection("orders").countDocuments());
    }
}

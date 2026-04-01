package com.ebac.orderservice.model;

import java.time.Instant;
import java.util.Map;

public class OrderEvent {

    private String id;
    private Instant createdAt;
    private String sourceService;
    private String status;
    private Map<String, Object> data;

    public OrderEvent() {
    }

    public OrderEvent(String id, Instant createdAt, String sourceService, String status, Map<String, Object> data) {
        this.id = id;
        this.createdAt = createdAt;
        this.sourceService = sourceService;
        this.status = status;
        this.data = data;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getSourceService() {
        return sourceService;
    }

    public void setSourceService(String sourceService) {
        this.sourceService = sourceService;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}

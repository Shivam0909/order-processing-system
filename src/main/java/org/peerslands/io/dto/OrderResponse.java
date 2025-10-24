package org.peerslands.io.dto;

import org.peerslands.io.model.OrderStatus;

import java.time.Instant;
import java.util.List;


public class OrderResponse {
    private Long id;
    private Instant createdAt;
    private OrderStatus status;
    private List<OrderItemResponse> items;


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Instant getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }


    public OrderStatus getStatus() {
        return status;
    }


    public void setStatus(OrderStatus status) {
        this.status = status;
    }


    public List<OrderItemResponse> getItems() {
        return items;
    }


    public void setItems(List<OrderItemResponse> items) {
        this.items = items;
    }
}

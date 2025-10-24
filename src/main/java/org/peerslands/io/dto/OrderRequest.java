package org.peerslands.io.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;


public class OrderRequest {
    @NotEmpty(message = "Order must have at least one item")
    private List<OrderItemRequest> items;


    public List<OrderItemRequest> getItems() {
        return items;
    }


    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}

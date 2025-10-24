package org.peerslands.io.controller;

import org.peerslands.io.dto.OrderResponse;
import org.peerslands.io.model.Order;
import org.peerslands.io.model.OrderStatus;
import org.peerslands.io.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }


    @PostMapping
    public ResponseEntity<Order> create(@RequestBody Order order) {
        return ResponseEntity.ok(service.createOrder(order));
    }


    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }


    @GetMapping
    public ResponseEntity<List<Order>> list(@RequestParam(required = false) OrderStatus status) {
        return ResponseEntity.ok(service.listAll(status));
    }


    @PostMapping("/{id}/cancel")
    public ResponseEntity<Order> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelOrder(id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,
            @RequestParam String status){
        return ResponseEntity.ok(service.updateOrderStatus(id, OrderStatus.valueOf(status)));
    }
}

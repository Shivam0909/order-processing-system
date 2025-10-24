package org.peerslands.io.service;

import jakarta.transaction.Transactional;
import org.peerslands.io.exception.NotFoundException;
import org.peerslands.io.model.Order;
import org.peerslands.io.model.OrderStatus;
import org.peerslands.io.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repo;


    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }


    @Transactional
    public Order createOrder(Order order) {
        order.setStatus(OrderStatus.PENDING);
        return repo.save(order);
    }


    public Order getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Order not found"));
    }


    public List<Order> listAll(OrderStatus status) {
        if (status == null) return repo.findAll();
        return repo.findByStatus(status);
    }


    @Transactional
    public Order cancelOrder(Long id) {
        Order order = getById(id);
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Only PENDING orders can be cancelled");
        }
        order.setStatus(OrderStatus.CANCELED);
        return repo.save(order);
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = repo.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
        order.setStatus(newStatus);
        return repo.save(order);
    }


    @Transactional
    public void markPendingToProcessing() {
        List<Order> pendingOrders = repo.findByStatus(OrderStatus.PENDING);
        pendingOrders.forEach(o -> o.setStatus(OrderStatus.PROCESSING));
        repo.saveAll(pendingOrders);
    }

}

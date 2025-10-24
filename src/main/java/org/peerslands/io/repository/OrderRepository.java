package org.peerslands.io.repository;

import org.peerslands.io.model.Order;
import org.peerslands.io.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByStatusIn(List<OrderStatus> statuses);
}

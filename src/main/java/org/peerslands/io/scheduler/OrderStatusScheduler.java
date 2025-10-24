package org.peerslands.io.scheduler;

import org.peerslands.io.service.OrderService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
public class OrderStatusScheduler {
    private final OrderService service;


    public OrderStatusScheduler(OrderService service) { this.service = service; }


    @Scheduled(fixedRateString = "PT5M") // Every 5 minutes
    public void movePendingToProcessing() {
        service.markPendingToProcessing();
    }
}

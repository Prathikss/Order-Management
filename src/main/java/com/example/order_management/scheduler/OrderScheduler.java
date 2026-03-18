package com.example.order_management.scheduler;


import com.example.order_management.repository.OrderRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderScheduler {

    private final OrderRepository orderRepository;

    public OrderScheduler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Scheduled(fixedRate = 30000)
    public void printOrderCount() {
        System.out.println("Total orders: " + orderRepository.count());
    }
}
package com.example.order_management.service;

import com.example.order_management.entity.Order;
import com.example.order_management.repository.OrderRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    @Qualifier("upiPayment")
    private PaymentService paymentService;

    @Value("${app.discount}")
    private double discount;

    @PostConstruct
    public void init() {
        System.out.println("OrderService initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("OrderService destroyed");
    }

    @Autowired
    private NotificationService notificationService;

    @Transactional
    public Order PlaceOrder(Order order) {
        double finalAmount = order.getPrice() - discount;
        paymentService.pay(finalAmount);
        notificationService.sendOrderConfirmation();
        return orderRepository.save(order);
    }

    @Cacheable("Order")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}

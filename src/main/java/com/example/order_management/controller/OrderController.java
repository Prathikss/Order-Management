package com.example.order_management.controller;

import com.example.order_management.entity.Order;
import com.example.order_management.repository.OrderRepository;
import com.example.order_management.service.OrderService;
import com.example.order_management.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {


    private OrderService orderService;
    @Autowired
    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }
    @Autowired
    private OrderRepository orderRepository;

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.PlaceOrder(order);
    }


    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}

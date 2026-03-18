package com.example.order_management.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevPaymentService implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("DEV MODE Payment: " + amount);
    }
}
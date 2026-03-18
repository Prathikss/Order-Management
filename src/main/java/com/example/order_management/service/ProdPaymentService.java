package com.example.order_management.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdPaymentService implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("PRODUCTION Payment: " + amount);
    }
}

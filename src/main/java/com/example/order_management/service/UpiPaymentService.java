package com.example.order_management.service;

import org.springframework.stereotype.Service;

@Service("upiPayment")
public class UpiPaymentService implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("Payment done using UPI: " + amount);
    }
}

package com.example.order_management.service;

import org.springframework.stereotype.Service;

@Service("creditCardPayment")
public class CreditCardPaymentService implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("Payment done using Credit Card: " + amount);
    }
}

package com.example.chapter10.service;

import com.example.chapter10.exception.NotEnoughMoneyException;
import com.example.chapter10.model.PaymentDetails;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentDetails processPayment() {
        throw new NotEnoughMoneyException();
    }
}

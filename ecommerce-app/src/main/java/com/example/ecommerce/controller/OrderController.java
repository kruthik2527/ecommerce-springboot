package com.example.ecommerce.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class OrderController {

    @PostMapping("/pay")
    public String simulatePayment() {
        return "Payment successful (simulated)";
    }
}

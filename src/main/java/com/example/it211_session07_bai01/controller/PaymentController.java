package com.example.it211_session07_bai01.controller;

import com.example.it211_session07_bai01.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentController {

    private final TransactionService transactionService;

    @PostMapping("/payment")
    public String processPayment() {
        transactionService.processPayment("123456789", 500000);
        return "OK";
    }

}

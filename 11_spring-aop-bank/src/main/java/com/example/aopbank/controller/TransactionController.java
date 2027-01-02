package com.example.aopbank.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.*;

import com.example.aopbank.service.BankTransactionService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/transaction")
@AllArgsConstructor
public class TransactionController {

    private final BankTransactionService service;

    @PostMapping("/transfer")
    public String transfer(
            @RequestParam int senderId,
            @RequestParam int receiverId,
            @RequestParam BigDecimal amount) {

        service.processTransfer(
            senderId, receiverId, amount);

        return "Transfer successful";
    }
}

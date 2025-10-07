package com.ofss.controller;

import com.ofss.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Deposit
    @PostMapping("/deposit/{accountNumber}")
    public ResponseEntity<Object> deposit(
            @PathVariable Long accountNumber,
            @RequestBody Map<String, BigDecimal> request) {
        BigDecimal amount = request.get("amount");
        return transactionService.deposit(accountNumber, amount);
    }

    // Withdraw
    @PostMapping("/withdraw/{accountNumber}")
    public ResponseEntity<Object> withdraw(
            @PathVariable Long accountNumber,
            @RequestBody Map<String, BigDecimal> request) {
        BigDecimal amount = request.get("amount");
        return transactionService.withdraw(accountNumber, amount);
    }

    // Transfer
    @PostMapping("/transfer/{sourceAccountNumber}/{targetAccountNumber}")
    public ResponseEntity<Object> transfer(
            @PathVariable Long sourceAccountNumber,
            @PathVariable Long targetAccountNumber,
            @RequestBody Map<String, BigDecimal> request) {
        BigDecimal amount = request.get("amount");
        return transactionService.transfer(sourceAccountNumber, targetAccountNumber, amount);
    }
}

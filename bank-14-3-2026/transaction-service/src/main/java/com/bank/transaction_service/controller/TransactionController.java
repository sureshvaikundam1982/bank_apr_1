package com.bank.transaction_service.controller;

import com.bank.transaction_service.model.Transaction;
import com.bank.transaction_service.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService service;

    // Constructor Injection (recommended instead of @Autowired)
    public TransactionController(TransactionService service) {
        this.service = service;
    }

    // Create Transaction (Deposit / Withdraw)
    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return service.createTransaction(transaction);
    }

    // Get transactions by Account ID
    @GetMapping("/account/{accountId}")
    public List<Transaction> getByAccount(@PathVariable Long accountId) {
        return service.getByAccountId(accountId);
    }

    // Get all transactions
    @GetMapping
    public List<Transaction> getAll() {
        return service.getAllTransactions();
    }

    // Test endpoint
    @GetMapping("/test")
    public String test() {
        return "Transaction Service Working";
    }
}
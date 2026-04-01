package com.bank.transaction_service.service;



import com.bank.transaction_service.feign.AccountClient;
import com.bank.transaction_service.model.Transaction;
import com.bank.transaction_service.repository.TransactionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repo;
    private final AccountClient accountClient;

    public TransactionService(TransactionRepository repo, AccountClient accountClient) {
        this.repo = repo;
        this.accountClient = accountClient;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "depositFallback")
    public Transaction createTransaction(Transaction transaction) {

        Long accountId = transaction.getAccountId();
        double amount = transaction.getAmount();

        if ("DEPOSIT".equalsIgnoreCase(transaction.getType())) {

            if (amount > 15000) {
                throw new RuntimeException("Deposit limit exceeded");
            }
            // Deposit → add money
            accountClient.updateBalance(accountId, amount);

        } else if ("WITHDRAW".equalsIgnoreCase(transaction.getType())) {

            // Withdraw → subtract money
            accountClient.updateBalance(accountId, -amount);

        } else {
            throw new RuntimeException("Invalid transaction type. Use DEPOSIT or WITHDRAW");
        }

        return repo.save(transaction);
    }

    public Transaction depositFallback(Transaction transaction, Throwable t) {

        System.out.println("Fallback triggered: " + t.getMessage());

        transaction.setStatus("FAILED");

        return repo.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return repo.findAll();
    }

    public List<Transaction> getByAccountId(Long accountId) {
        return repo.findByAccountId(accountId);
    }
}
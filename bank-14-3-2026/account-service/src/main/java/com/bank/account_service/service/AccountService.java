package com.bank.account_service.service;

import com.bank.account_service.model.Account;
import com.bank.account_service.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository repo;

    // Constructor Injection (recommended)
    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account create(Account account) {
        return repo.save(account);
    }

    public List<Account> getAll() {
        return repo.findAll();
    }

    @Transactional
    public String updateBalance(Long id, double amount) {

        Account account = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

        double newBalance = account.getBalance() + amount;

        // 🚨 Prevent negative balance (important)
        if (newBalance < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(newBalance);
          repo.save(account);
        repo.flush();
        return "Balance updated successfully";
    }
}
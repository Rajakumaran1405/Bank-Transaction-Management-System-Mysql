package service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import Entity.Account;
import repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repo;

    public AccountServiceImpl(AccountRepository repo) {
        this.repo = repo;
    }

    @Override
    public Account createAccount(Account acc) {

        if (acc.getBalance() < 1000) {
            throw new RuntimeException("Initial balance must be at least ₹1000");
        }

        acc.setStatus("ACTIVE");
        return repo.save(acc);
    }

    @Override
    public Account deposit(Long id, double amount) {

        Account acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        acc.setLastTransactionType("DEPOSIT");
        acc.setLastTransactionAmount(amount);
        acc.setLastTransactionAt(LocalDateTime.now());

        return repo.save(acc);
    }

    @Override
    public Account withdraw(Long id, double amount) {

        Account acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance() - amount < 0) {
            throw new RuntimeException("Balance cannot be negative");
        }

        acc.setBalance(acc.getBalance() - amount);
        acc.setLastTransactionType("WITHDRAW");
        acc.setLastTransactionAmount(amount);
        acc.setLastTransactionAt(LocalDateTime.now());

        return repo.save(acc);
    }

    @Override
    public double getBalance(Long id) {

        Account acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return acc.getBalance();
    }
}

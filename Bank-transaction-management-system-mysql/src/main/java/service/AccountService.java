package service;

import Entity.Account;

public interface AccountService {

    Account createAccount(Account account);
    Account deposit(Long id, double amount);
    Account withdraw(Long id, double amount);
    double getBalance(Long id);
}


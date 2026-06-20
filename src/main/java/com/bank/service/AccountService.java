package com.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.model.Account;
import com.bank.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    public Account createAccount(Account acc) {
        return repo.save(acc);
    }

    public Account getAccount(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Account deposit(Long id, double amount) {
        Account acc = getAccount(id);
        acc.setBalance(acc.getBalance() + amount);
        return repo.save(acc);
    }

    public Account withdraw(Long id, double amount) {
        Account acc = getAccount(id);
        if(acc.getBalance() < amount){
            throw new RuntimeException("Insufficient Balance");
        }
        acc.setBalance(acc.getBalance() - amount);
        return repo.save(acc);
    }
}

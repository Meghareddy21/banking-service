package com.bank.service;

import com.bank.model.Account;
import com.bank.repo.AccountRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private static final Logger log = LoggerFactory.getLogger(AccountService.class);

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(Account acc) {
        log.info("Creating account: {}", acc.getAccountNumber());
        return repo.save(acc);
    }

    public Account getAccount(String accNumber) {
        log.info("Fetching account: {}", accNumber);
        return repo.findByAccountNumber(accNumber);
    }

    public Account updateBalance(String accNumber, Double amount) {
        log.info("Updating balance for account {} by {}", accNumber, amount);

        Account acc = repo.findByAccountNumber(accNumber);
        if (acc == null) {
            log.error("Account not found: {}", accNumber);
            throw new RuntimeException("Account not found");
        }

        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);

        log.info("New balance for {} = {}", accNumber, acc.getBalance());

        return acc;
    }

    public Account updateStatus(String accNumber, Boolean active) {
        log.info("Updating status for {} → {}", accNumber, active);

        Account acc = repo.findByAccountNumber(accNumber);
        if (acc == null) {
            log.error("Account not found: {}", accNumber);
            throw new RuntimeException("Account not found");
        }

        acc.setActive(active);
        repo.save(acc);

        return acc;
    }
}

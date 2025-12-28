package com.bank.service;

import com.bank.client.AccountClient;
import com.bank.client.NotificationClient;
import com.bank.model.Transaction;
import com.bank.repository.TransactionRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    private final TransactionRepository repo;
    private final AccountClient accountClient;
    private final NotificationClient notificationClient;

    public TransactionService(TransactionRepository repo,
                              AccountClient accountClient,
                              NotificationClient notificationClient) {

        this.repo = repo;
        this.accountClient = accountClient;
        this.notificationClient = notificationClient;
    }

    private String generateTxnId() {
        return "TXN-" + System.currentTimeMillis();
    }

    // --------------------- DEPOSIT ----------------------
    @CircuitBreaker(name = "accountService", fallbackMethod = "fallback")
    public Transaction deposit(String accNumber, Double amount) {

        log.info("Starting deposit → Account: {}, Amount: {}", accNumber, amount);

        accountClient.updateBalance(accNumber, Map.of("amount", amount));

        Transaction t = new Transaction();
        t.setTransactionId(generateTxnId());
        t.setType("DEPOSIT");
        t.setAmount(amount);
        t.setTimestamp(new Date());
        t.setStatus("SUCCESS");
        t.setSourceAccount(accNumber);

        repo.save(t);

        log.info("Deposit completed. TXN: {}", t.getTransactionId());

        notificationClient.send(Map.of(
                "transactionId", t.getTransactionId(),
                "message", "Deposit successful"
        ));

        return t;
    }

    // ------------------- WITHDRAW -------------------------
    @CircuitBreaker(name = "accountService", fallbackMethod = "fallback")
    public Transaction withdraw(String accNumber, Double amount) {

        log.info("Starting withdrawal → Account: {}, Amount: {}", accNumber, amount);

        accountClient.updateBalance(accNumber, Map.of("amount", -amount));

        Transaction t = new Transaction();
        t.setTransactionId(generateTxnId());
        t.setType("WITHDRAW");
        t.setAmount(amount);
        t.setTimestamp(new Date());
        t.setStatus("SUCCESS");
        t.setSourceAccount(accNumber);

        repo.save(t);

        log.info("Withdrawal successful. TXN: {}", t.getTransactionId());

        notificationClient.send(Map.of(
                "transactionId", t.getTransactionId(),
                "message", "Withdrawal successful"
        ));

        return t;
    }

    // -------------------- TRANSFER ------------------------
    @CircuitBreaker(name = "accountService", fallbackMethod = "fallback")
    public Transaction transfer(String src, String dest, Double amount) {

        log.info("Starting transfer → From: {}, To: {}, Amount: {}", src, dest, amount);

        accountClient.updateBalance(src, Map.of("amount", -amount));
        accountClient.updateBalance(dest, Map.of("amount", amount));

        Transaction t = new Transaction();
        t.setTransactionId(generateTxnId());
        t.setType("TRANSFER");
        t.setAmount(amount);
        t.setTimestamp(new Date());
        t.setStatus("SUCCESS");
        t.setSourceAccount(src);
        t.setDestinationAccount(dest);

        repo.save(t);

        log.info("Transfer successful. TXN: {}", t.getTransactionId());

        notificationClient.send(Map.of(
                "transactionId", t.getTransactionId(),
                "message", "Transfer successful"
        ));

        return t;
    }

    public List<Transaction> getTransactions(String accNumber) {
        log.info("Fetching transactions for account: {}", accNumber);
        return repo.findBySourceAccount(accNumber);
    }

    // ------------------ FALLBACK --------------------------
    public Transaction fallback(String accNumber, Double amount, Throwable e) {

        log.error("Transaction failed! FALLBACK triggered → Account: {}, Amount: {}, Error: {}",
                accNumber, amount, e.getMessage());

        Transaction t = new Transaction();
        t.setTransactionId(generateTxnId());
        t.setTimestamp(new Date());
        t.setType("ERROR");
        t.setStatus("FAILED");
        t.setSourceAccount(accNumber);
        t.setAmount(amount);

        repo.save(t);

        return t;
    }
}

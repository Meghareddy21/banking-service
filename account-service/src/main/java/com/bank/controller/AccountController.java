package com.bank.controller;

import com.bank.model.Account;
import com.bank.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private static final Logger log = LoggerFactory.getLogger(AccountController.class);

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Account acc) {
        log.info("API CALL → Create Account: {}", acc.getAccountNumber());
        return ResponseEntity.ok(service.createAccount(acc));
    }

    @GetMapping("/{accNumber}")
    public ResponseEntity<?> get(@PathVariable String accNumber) {
        log.info("API CALL → Get Account: {}", accNumber);
        return ResponseEntity.ok(service.getAccount(accNumber));
    }

    @PutMapping("/{accNumber}/balance")
    public ResponseEntity<?> updateBalance(
            @PathVariable String accNumber,
            @RequestBody Map<String, Object> body) {

        log.info("API CALL → Update Balance: {}", accNumber);

        Double amount = Double.valueOf(body.get("amount").toString());
        return ResponseEntity.ok(service.updateBalance(accNumber, amount));
    }

    @PutMapping("/{accNumber}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable String accNumber,
            @RequestBody Boolean active) {

        log.info("API CALL → Update Status: {} → {}", accNumber, active);
        return ResponseEntity.ok(service.updateStatus(accNumber, active));
    }
}

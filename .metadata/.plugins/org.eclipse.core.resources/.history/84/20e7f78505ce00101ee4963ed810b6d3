package com.bank.controller;


import com.bank.model.Transaction;
import com.bank.service.TransactionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(
                service.deposit((String) body.get("accountNumber"),
                                Double.valueOf(body.get("amount").toString()))
        );
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(
                service.withdraw((String) body.get("accountNumber"),
                                 Double.valueOf(body.get("amount").toString()))
        );
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(
                service.transfer(
                        (String) body.get("sourceAccount"),
                        (String) body.get("destinationAccount"),
                        Double.valueOf(body.get("amount").toString())
                )
        );
    }

    @GetMapping("/account/{accNumber}")
    public ResponseEntity<?> getTxns(@PathVariable String accNumber) {
        return ResponseEntity.ok(service.getTransactions(accNumber));
    }
}


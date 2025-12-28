package com.bank.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "account-service")
public interface AccountClient {

    @PutMapping("/api/accounts/{accNumber}/balance")
    void updateBalance(@PathVariable String accNumber,
                       @RequestBody Map<String, Object> body);

    @GetMapping("/api/accounts/{accNumber}")
    Object getAccount(@PathVariable String accNumber);
}


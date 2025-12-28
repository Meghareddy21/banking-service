package com.bank.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController


@RequestMapping("/api/notifications")
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    @PostMapping("/send")
    public ResponseEntity<?> sendNotification(@RequestBody Map<String, String> msg) {

        log.info("📩 Notification received --> {}", msg);

        return ResponseEntity.ok(
                Map.of("status", "SENT", "message", "Notification logged successfully")
        );
    }
}

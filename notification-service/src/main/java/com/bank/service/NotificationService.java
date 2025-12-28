package com.bank.service;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    public String send(Map<String, Object> data) {
        logger.info("NOTIFICATION-SERVICE: Sending notification -> {}", data);
        return "Notification sent successfully";
    }
}

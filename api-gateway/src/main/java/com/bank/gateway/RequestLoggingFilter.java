package com.bank.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Configuration
public class RequestLoggingFilter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Bean
    public GlobalFilter logFilter() {
        return (exchange, chain) -> {

            String requestId = UUID.randomUUID().toString();
            exchange.getRequest().mutate().header("X-Request-ID", requestId).build();

            logger.info("➡ Incoming Request | Method: {} | URL: {} | RequestID: {}",
                    exchange.getRequest().getMethod(),
                    exchange.getRequest().getURI(),
                    requestId);

            return chain.filter(exchange)
                    .then(
                        Mono.fromRunnable(() ->
                            logger.info("⬅ Response Sent | RequestID: {} | Status: {}",
                                requestId,
                                exchange.getResponse().getStatusCode())
                        )
                    );
        };
    }
}

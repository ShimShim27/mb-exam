package com.bank.account.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "rest.controller")
public class RestControllerPathConfig {
    private Transaction transaction;
    private Account account;

    @Data
    public static class Account {
        private String basePath;
    }

    @Data
    public static class Transaction{
        private String basePath;
    }

}

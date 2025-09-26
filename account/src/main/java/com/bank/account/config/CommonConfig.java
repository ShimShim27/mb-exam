package com.bank.account.config;

import com.bank.account.mapper.AccountMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfig {
    @Bean
    public AccountMapper accountMapper() {
        return AccountMapper.INSTANCE;
    }
}

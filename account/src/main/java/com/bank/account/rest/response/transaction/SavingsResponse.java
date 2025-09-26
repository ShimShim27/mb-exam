package com.bank.account.rest.response.transaction;

import com.bank.account.enums.AccountType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SavingsResponse {
    private long accountNumber;
    private AccountType accountType;
    private BigDecimal availableBalance;
}

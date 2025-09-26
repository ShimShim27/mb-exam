package com.bank.transaction.rest.response.savings;

import com.bank.transaction.enums.AccountType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SavingsResponse {
    private long accountNumber;
    private AccountType accountType;
    private BigDecimal availableBalance;
}

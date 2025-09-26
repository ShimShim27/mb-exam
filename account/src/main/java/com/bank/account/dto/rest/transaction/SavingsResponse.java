package com.bank.account.dto.rest.transaction;

import com.bank.account.enums.AccountType;
import lombok.Data;

@Data
public class SavingsResponse {
    private int accountNumber;
    private AccountType accountType;
    private String availableBalance;
}

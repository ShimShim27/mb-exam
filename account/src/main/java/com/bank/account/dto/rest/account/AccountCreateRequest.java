package com.bank.account.dto.rest.account;

import com.bank.account.enums.AccountType;
import lombok.Data;

@Data
public class AccountCreateRequest {
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private AccountType accountType;
}

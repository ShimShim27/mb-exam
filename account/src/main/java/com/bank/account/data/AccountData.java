package com.bank.account.data;

import com.bank.account.enums.AccountType;
import lombok.Data;

@Data
public class AccountData {
    private String name;
    private String mobile;
    private String email;
    private String address1;
    private String address2;
    private AccountType accountType;
}

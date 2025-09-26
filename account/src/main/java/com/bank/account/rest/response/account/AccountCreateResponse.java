package com.bank.account.rest.response.account;

import lombok.Data;

@Data
public class AccountCreateResponse {
    private String customerNumber;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

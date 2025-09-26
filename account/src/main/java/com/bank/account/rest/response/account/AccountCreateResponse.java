package com.bank.account.rest.response.account;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountCreateResponse {
    private long customerNumber;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

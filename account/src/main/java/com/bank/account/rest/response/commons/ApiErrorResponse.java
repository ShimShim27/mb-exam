package com.bank.account.rest.response.commons;

import lombok.Data;

@Data
public class ApiErrorResponse {
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

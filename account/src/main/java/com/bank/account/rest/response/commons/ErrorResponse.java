package com.bank.account.rest.response.commons;

import lombok.Data;

@Data
public class ErrorResponse {
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

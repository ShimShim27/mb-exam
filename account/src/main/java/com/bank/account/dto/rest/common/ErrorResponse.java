package com.bank.account.dto.rest.common;

import lombok.Data;

@Data
public class ErrorResponse {
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

package com.bank.account.exception;

public class ApiException extends RuntimeException{
    ApiException(final String message) {
        super(message);
    }
}

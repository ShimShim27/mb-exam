package com.bank.account.handler;

import com.bank.account.rest.response.commons.ApiErrorResponse;
import com.bank.account.exception.ApiException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler({ApiException.class})
    public ResponseEntity<ApiErrorResponse> handleApiException(final ApiException exception) {
        final ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setTransactionStatusCode(exception.getErrorStatusCode());
        apiErrorResponse.setTransactionStatusDescription(exception.getMessage());
        return ResponseEntity.status(apiErrorResponse.getTransactionStatusCode())
                .body(apiErrorResponse);
    }
}

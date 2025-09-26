package com.bank.account.validation;

import com.bank.account.dto.rest.common.ErrorResponse;
import com.bank.account.exception.ApiException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler({ApiException.class})
    public ResponseEntity<ErrorResponse> handleApiException(final ApiException exception) {
        //TODO
        return ResponseEntity.internalServerError().build();
    }
}

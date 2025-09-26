package com.bank.account.handler;

import com.bank.account.rest.response.commons.ApiErrorResponse;
import com.bank.account.exception.ApiException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class ApiExceptionHandler  extends ResponseEntityExceptionHandler {
    private final static String INVALID_INPUT_FORMAT = "Invalid input for field %s";

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        final int statusCode = status.value();
        String message = "";
        for (FieldError error : ex.getBindingResult().getFieldErrors()){
            message = String.format(INVALID_INPUT_FORMAT,error.getField() );
            break;
        }
        final ApiErrorResponse apiErrorResponse =createApiErrorResponse(
                statusCode,message
        );

        return ResponseEntity.status(statusCode).body(apiErrorResponse);
    }

    @ExceptionHandler({ApiException.class})
    public ResponseEntity<ApiErrorResponse> handleApiException(final ApiException exception) {
        final ApiErrorResponse apiErrorResponse =createApiErrorResponse(
                exception.getErrorStatusCode(),
                exception.getMessage()
        );
        return ResponseEntity.status(apiErrorResponse.getTransactionStatusCode())
                .body(apiErrorResponse);
    }

    private ApiErrorResponse createApiErrorResponse(final int statusCode, final String description) {
        final ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setTransactionStatusCode(statusCode);
        apiErrorResponse.setTransactionStatusDescription(description);
        return apiErrorResponse;
    }
}

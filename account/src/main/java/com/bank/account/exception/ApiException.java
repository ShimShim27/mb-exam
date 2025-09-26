package com.bank.account.exception;

import com.bank.account.constant.FieldConstraintsConstant;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ApiException extends RuntimeException{
    public static String NAME_REQUIRED = "Name is required field";
    public static String MOBILE_REQUIRED = "Mobile number is required field";
    public static String EMAIL_REQUIRED = "Email is required field";
    public static String ADDRESS1_REQUIRED = "Address 1 is required field";
    public static String ACCOUNT_TYPE_REQUIRED = "Account type is required field";
    public static String EMAIL_INVALID_FORMAT = "Invalid email format";
    public static String NAME_INVALID_LENGTH =
            String.format("Name should be max of %s characters", FieldConstraintsConstant.NAME_MAX_LENGTH);
    public static String MOBILE_INVALID_LENGTH =
            String.format("Mobile number should be max of %s characters", FieldConstraintsConstant.MOBILE_MAX_LENGTH);
    public static String EMAIL_INVALID_LENGTH =
            String.format("Email should be max of %s characters", FieldConstraintsConstant.EMAIL_MAX_LENGTH);

    public static String ADDRESS1_INVALID_LENGTH =
            String.format("Address 1 should be max of %s characters", FieldConstraintsConstant.ADDRESS1_MAX_LENGTH);

    public static String ADDRESS2_INVALID_LENGTH =
            String.format("Address 2 should be max of %s characters", FieldConstraintsConstant.ADDRESS2_MAX_LENGTH);

    public static String CUSTOMER_NOT_FOUND = "Customer not found";

    public static String ACCOUNT_TYPE_NOT_VALID = "Account type not valid";

    private int errorStatusCode = HttpStatus.BAD_REQUEST.value();

    public ApiException(final String message) {
        super(message);
    }
}

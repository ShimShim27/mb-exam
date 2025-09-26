package com.bank.account.exception;

public class ApiException extends RuntimeException{
    public static String CUSTOMER_NAME_REQUIRED;
    public static String CUSTOMER_MOBILE_REQUIRED;
    public static String CUSTOMER_EMAIL_REQUIRED;
    public static String ADDRESS1_REQUIRED;
    public static String ACCOUNT_TYPE_REQUIRED;
    public static String CUSTOMER_EMAIl_INVALID_FORMAT;
    public static String CUSTOMER_NAME_INVALID_LENGTH;
    public static String CUSTOMER_MOBILE_INVALID_LENGTH;
    public static String CUSTOMER_EMAIL_INVALID_LENGTH;

    public static String ADDRESS1_INVALID_LENGTH;
    public static String CUSTOMER_ADDRESS2_INVALID_LENGTH;


    ApiException(final String message) {
        super(message);
    }
}

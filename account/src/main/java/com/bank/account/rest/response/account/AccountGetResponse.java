package com.bank.account.rest.response.account;

import com.bank.account.rest.response.transaction.SavingsResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
public class AccountGetResponse {
    private long customerNumber;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private List<SavingsResponse> savings;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

package com.bank.account.dto.rest.account;

import com.bank.account.dto.rest.transaction.SavingsResponse;
import lombok.Data;

import java.util.List;

@Data
public class AccountGetResponse {
    private String customerNumber;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private List<SavingsResponse> savings;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}

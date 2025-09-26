package com.bank.account.service;

import com.bank.account.constant.ApiMessageConstant;
import com.bank.account.constant.FieldConstraintsConstant;
import com.bank.account.data.AccountData;
import com.bank.account.entity.Account;
import com.bank.account.enums.AccountType;
import com.bank.account.exception.ApiException;
import com.bank.account.mapper.AccountMapper;
import com.bank.account.rest.client.TransactionRestClient;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountCreateResponse;
import com.bank.account.rest.response.account.AccountGetResponse;
import com.bank.account.repo.AccountRepository;
import com.bank.account.rest.response.transaction.SavingsResponse;
import com.bank.account.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    @Autowired
    private TransactionRestClient transactionRestClient;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountMapper accountMapper;

    public AccountCreateResponse createAccount(final AccountCreateRequest createRequest) {
        validateCreateRequest(createRequest);
        final AccountData accountData = accountMapper.accountCreateRequestToAccountData(createRequest);
        final Account account = accountMapper.accountDataToAccount(accountData);
        final Account newAccount = accountRepository.save(account);

        return AccountCreateResponse.builder()
                .customerNumber(newAccount.getId())
                .transactionStatusCode(HttpStatus.CREATED.value())
                .transactionStatusDescription(ApiMessageConstant.CUSTOMER_CREATED)
                .build();
    }

    private void validateCreateRequest(final AccountCreateRequest createRequest) {
        final String name = createRequest.getCustomerName();
        final String mobile = createRequest.getCustomerMobile();
        final String email = createRequest.getCustomerEmail();
        final String address1 = createRequest.getAddress1();
        final String address2 = createRequest.getAddress2();
        final AccountType accountType = createRequest.getAccountType();

        if (StringUtil.isEmpty(name)) {
            throw new ApiException(ApiException.NAME_REQUIRED);
        }

        if (StringUtil.isEmpty(mobile)) {
            throw new ApiException(ApiException.MOBILE_REQUIRED);
        }

        if (StringUtil.isEmpty(email)) {
            throw new ApiException(ApiException.EMAIL_REQUIRED);
        }

        if (StringUtil.isEmpty(address1)) {
            throw new ApiException(ApiException.ADDRESS1_REQUIRED);
        }

        if (name.length() > FieldConstraintsConstant.NAME_MAX_LENGTH) {
            throw new ApiException(ApiException.NAME_INVALID_LENGTH);
        }

        if (mobile.length() > FieldConstraintsConstant.MOBILE_MAX_LENGTH) {
            throw new ApiException(ApiException.MOBILE_INVALID_LENGTH);
        }

        if (email.length() > FieldConstraintsConstant.EMAIL_MAX_LENGTH) {
            throw new ApiException(ApiException.EMAIL_INVALID_LENGTH);
        }


        if (address1.length() > FieldConstraintsConstant.ADDRESS1_MAX_LENGTH) {
            throw new ApiException(ApiException.ADDRESS1_INVALID_LENGTH);
        }

        if (!StringUtil.isEmpty(address2)
                && address2.length() > FieldConstraintsConstant.ADDRESS2_MAX_LENGTH) {
            throw new ApiException(ApiException.ADDRESS2_INVALID_LENGTH);
        }

        if (!StringUtil.isAnEmail(email)) {
            throw new ApiException(ApiException.EMAIL_INVALID_FORMAT);
        }

        if (accountType == null) {
            throw new ApiException(ApiException.ACCOUNT_TYPE_REQUIRED);
        }
    }


    public AccountGetResponse getAccount(final long customerNumber) {
        final Account account = accountRepository.findById(customerNumber)
                .orElse(null);

        if (account == null) {
            final ApiException apiException = new ApiException(ApiException.CUSTOMER_NOT_FOUND);
            apiException.setErrorStatusCode(HttpStatus.NOT_FOUND.value());
            throw apiException;
        }
        final AccountGetResponse accountGetResponse = accountMapper.accountToAccountGetResponse(account);
        final ResponseEntity<List<SavingsResponse>> restClientSavings = transactionRestClient.getSavings(customerNumber);
        if (restClientSavings.getStatusCode() != HttpStatus.OK){
           throw new ApiException("");
        }

        final List<SavingsResponse> savingsResponseList = restClientSavings.getBody();
        accountGetResponse.setSavings(savingsResponseList);
        accountGetResponse.setTransactionStatusCode(HttpStatus.FOUND.value());
        accountGetResponse.setTransactionStatusDescription(ApiMessageConstant.CUSTOMER_FOUND);
        return accountGetResponse;
    }
}

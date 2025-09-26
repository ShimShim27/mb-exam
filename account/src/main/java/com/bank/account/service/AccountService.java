package com.bank.account.service;

import com.bank.account.base.rest.TransactionRestClient;
import com.bank.account.dto.rest.account.AccountCreateRequest;
import com.bank.account.dto.rest.account.AccountCreateResponse;
import com.bank.account.dto.rest.account.AccountGetResponse;
import com.bank.account.repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @Autowired
    private TransactionRestClient transactionRestClient;

    @Autowired
    private AccountRepository accountRepository;

    public AccountCreateResponse createAccount(final AccountCreateRequest request) {

        return new AccountCreateResponse();
    }



    public AccountGetResponse getAccount(final int customerNumber) {
        return new AccountGetResponse();
    }
}

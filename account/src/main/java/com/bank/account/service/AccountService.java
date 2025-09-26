package com.bank.account.service;

import com.bank.account.data.AccountData;
import com.bank.account.mapper.AccountMapper;
import com.bank.account.rest.client.TransactionRestClient;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountCreateResponse;
import com.bank.account.rest.response.account.AccountGetResponse;
import com.bank.account.repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @Autowired
    private TransactionRestClient transactionRestClient;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountMapper accountMapper;

    public AccountCreateResponse createAccount(final AccountCreateRequest request) {
        final AccountData accountData = accountMapper.accountCreateRequestToAccountData(request);
        return new AccountCreateResponse();
    }



    public AccountGetResponse getAccount(final int customerNumber) {
        return new AccountGetResponse();
    }
}

package com.bank.account.controller;

import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountCreateResponse;
import com.bank.account.rest.response.account.AccountGetResponse;
import com.bank.account.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${rest.controller.account.base-path}")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    ResponseEntity<AccountCreateResponse> createAccount(
            final AccountCreateRequest accountCreateRequest
            ) {
        final AccountCreateResponse response = accountService.createAccount(accountCreateRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping("{customerNumber}")
    ResponseEntity<AccountGetResponse> getAccount(@PathVariable final int customerNumber) {
        final AccountGetResponse response = accountService.getAccount(customerNumber);
        return ResponseEntity.status(HttpStatus.FOUND)
                .body(response);
    }
}

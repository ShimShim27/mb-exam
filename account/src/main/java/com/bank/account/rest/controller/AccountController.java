package com.bank.account.rest.controller;

import com.bank.account.config.RestControllerPathConfig;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountCreateResponse;
import com.bank.account.rest.response.account.AccountGetResponse;
import com.bank.account.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("${rest.controller.account.base-path}")
public class AccountController {
    @Autowired
    private RestControllerPathConfig restControllerPathConfig;
    @Autowired
    private AccountService accountService;

    @PostMapping("/")
    ResponseEntity<AccountCreateResponse> createAccount(
            @RequestBody final AccountCreateRequest accountCreateRequest
    ) {
        final AccountCreateResponse response = accountService.createAccount(accountCreateRequest);
        final String createdPath = String.format("%s/%s",
                restControllerPathConfig.getAccount().getBasePath(), response.getCustomerNumber());
        return ResponseEntity.created(URI.create(createdPath))
                .body(response);
    }


    @GetMapping("{customerNumber}")
    ResponseEntity<AccountGetResponse> getAccount(@PathVariable final long customerNumber) {
        final AccountGetResponse response = accountService.getAccount(customerNumber);
        return ResponseEntity.status(HttpStatus.FOUND)
                .body(response);
    }
}

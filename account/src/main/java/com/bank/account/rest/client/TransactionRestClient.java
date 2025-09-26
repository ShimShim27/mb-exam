package com.bank.account.rest.client;

import com.bank.account.rest.response.transaction.SavingsResponse;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("${rest.controller.transaction}")
public interface TransactionRestClient {

    @GetMapping("savings/{customerNumber}")
    ResponseEntity<PagedModel<SavingsResponse>> getSavings(@PathVariable  final String customerNumber);
}

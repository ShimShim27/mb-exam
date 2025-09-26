package com.bank.transaction.rest.controller;

import com.bank.transaction.enums.AccountType;
import com.bank.transaction.rest.response.savings.SavingsResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("${rest.controller.transaction.base-path}")
public class TransactionController {

    @GetMapping("savings/{customerNumber}")
    ResponseEntity<List<SavingsResponse>> getSavings(@PathVariable final long customerNumber) {
        final SavingsResponse savingsResponse = new SavingsResponse();
        savingsResponse.setAccountNumber(1001);
        savingsResponse.setAccountType(AccountType.Savings);
        savingsResponse.setAvailableBalance(new BigDecimal(500));
        final List<SavingsResponse> savingsResponseList = new ArrayList<>();
        savingsResponseList.add(savingsResponse);
        return ResponseEntity.ok(savingsResponseList);
    }
}

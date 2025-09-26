package com.bank.account.enums;

import lombok.Getter;

@Getter
public enum AccountType {
    Y("Y"),
    Savings("S"),
    Checking("C");

    private final String type;
    AccountType(final String type) {
        this.type = type;
    }
}

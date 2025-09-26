package com.bank.account.enums;

import lombok.Getter;

@Getter
public enum AccountType {
    Y("Y"),
    S("Savings"),
    C("Checking");

    private final String type;
    AccountType(final String type) {
        this.type = type;
    }
}

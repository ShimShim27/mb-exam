package com.bank.account.mapper;

import com.bank.account.data.AccountData;
import com.bank.account.entity.Account;
import com.bank.account.enums.AccountType;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountGetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper
public abstract class AccountMapper {
    public static final AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

    @Mapping(source = "customerName", target = "name")
    @Mapping(source = "customerMobile", target = "mobile")
    @Mapping(source = "customerEmail", target = "email")
    @Mapping(source = "accountType", target = "accountType", qualifiedByName = "accountStringToEnum")
    public abstract AccountData accountCreateRequestToAccountData(final AccountCreateRequest createRequest);

    @Mapping(source = "accountType", target = "accountType", qualifiedByName = "accountTypeEnumToString")
    public abstract Account accountDataToAccount(final AccountData accountData);

    @Mapping(source = "id", target = "customerNumber")
    @Mapping(source = "name", target = "customerName")
    @Mapping(source = "mobile", target = "customerMobile")
    @Mapping(source = "email", target = "customerEmail")
    public abstract AccountGetResponse accountToAccountGetResponse(final Account account);

    @Named("accountTypeEnumToString")
    public static String accountTypeEnumToString(final AccountType accountType) {
        return accountType.getType();
    }

    @Named("accountStringToEnum")
    public static AccountType accountStringToEnum(final String accountTypeString) {
        for (AccountType accountType: AccountType.values()) {
            if (accountType.getType().equals(accountTypeString)) return accountType;
        }

        return null;
    }
}

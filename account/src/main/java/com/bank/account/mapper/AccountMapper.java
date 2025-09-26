package com.bank.account.mapper;

import com.bank.account.data.AccountData;
import com.bank.account.entity.Account;
import com.bank.account.rest.request.account.AccountCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AccountMapper {
    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);
    AccountData accountCreateRequestToAccountData(final AccountCreateRequest createRequest);
    Account accountDataToAccount(final AccountData accountData);

}

package com.bank.account.unit.service;

import com.bank.account.data.AccountData;
import com.bank.account.entity.Account;
import com.bank.account.enums.AccountType;
import com.bank.account.exception.ApiException;
import com.bank.account.mapper.AccountMapper;
import com.bank.account.repo.AccountRepository;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.service.AccountService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {
    @Mock
    private AccountRepository accountRepository;

    @Mock
    private AccountMapper accountMapper;

    @InjectMocks
    private AccountService accountService;

    @Test
    @DisplayName("Create account validate customer name")
    void createAccountValidateUsername() {
        setupCreateAccountMocks();

        final AccountCreateRequest request = createAccountCreateRequestObject();
        request.setCustomerName(null);

        ApiException apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.NAME_REQUIRED, apiException.getMessage(),
                "No customer name should throw error");

        request.setCustomerName("");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request),
                "Empty customer name should throw error");
        assertEquals(ApiException.NAME_REQUIRED, apiException.getMessage());


        request.setCustomerName("Jaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.NAME_INVALID_LENGTH, apiException.getMessage(),
                "Invalid customer name length should throw error");

        request.setCustomerName("John Travolta");
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Valid customer name should not throw any error");


    }

    @Test
    @DisplayName("Create account validate customer mobile")
    void createAccountValidateCustomerMobile() {
        setupCreateAccountMocks();

        final AccountCreateRequest request = createAccountCreateRequestObject();
        request.setCustomerMobile(null);


        ApiException apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.MOBILE_REQUIRED, apiException.getMessage(),
                "No customer mobile should throw error");

        request.setCustomerMobile("");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request),
                "Empty customer mobile should throw error");
        assertEquals(ApiException.MOBILE_REQUIRED, apiException.getMessage());


        request.setCustomerMobile("8888888888888881283821111111111111111111111111111111111111111111111111111111111111111111111111111111");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.MOBILE_INVALID_LENGTH, apiException.getMessage(),
                "Invalid customer mobile length should throw error");

        request.setCustomerMobile("17283219");
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Valid customer mobile should not throw any error");
    }

    @Test
    @DisplayName("Create account validate customer email")
    void createAccountValidateCustomerEmail() {
        setupCreateAccountMocks();

        final AccountCreateRequest request = createAccountCreateRequestObject();
        request.setCustomerEmail(null);

        ApiException apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.EMAIL_REQUIRED, apiException.getMessage(),
                "No customer email should throw error");

        request.setCustomerEmail("");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request),
                "Empty customer email should throw error");
        assertEquals(ApiException.EMAIL_REQUIRED, apiException.getMessage());


        request.setCustomerEmail("test@gmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmail.com");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.EMAIL_INVALID_LENGTH, apiException.getMessage(),
                "Invalid customer email length should throw error");

        request.setCustomerEmail("test test");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.EMAIL_INVALID_FORMAT, apiException.getMessage(),
                "Invalid customer email format should throw error");

        request.setCustomerEmail("test@gmail.com");
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Valid customer mobile should not throw any error");

    }


    @Test
    @DisplayName("Create account validate address1")
    void createAccountValidateAddress1() {
        setupCreateAccountMocks();

        final AccountCreateRequest request = createAccountCreateRequestObject();
        request.setAddress1(null);

        ApiException apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.ADDRESS1_REQUIRED, apiException.getMessage(),
                "No address1 should throw error");

        request.setAddress1("");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request),
                "Empty address1 should throw error");
        assertEquals(ApiException.ADDRESS1_REQUIRED, apiException.getMessage());


        request.setAddress1("23j21k3j21lk3j123j23j21 3123n21k3h21j 3kj213kj21h3 1j2h31kj23h1kj2312893712983213 12312i3123 1j23b1231j23 1j23v123 1j2 3j2");
        apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.ADDRESS1_INVALID_LENGTH, apiException.getMessage(),
                "Invalid address1 length should throw error");

        request.setAddress1("Makati Makati");
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Valid address1 should not throw any error");
    }

    @Test
    @DisplayName("Create account validate address2")
    void createAccountValidateAddress2() {
        setupCreateAccountMocks();

        final AccountCreateRequest request = createAccountCreateRequestObject();
        request.setAddress2(null);

        request.setAddress2("23j21k3j21lk3j123j23j21 3123n21k3h21j 3kj213kj21h3 1j2h31kj23h1kj2312893712983213 12312i3123 1j23b1231j23 1j23v123 1j2 3j2");
        final ApiException apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.ADDRESS2_INVALID_LENGTH, apiException.getMessage(),
                "Invalid address 2 length should throw error");

        request.setAddress2(null);
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Null address2 should not throw any error");

        request.setAddress2("");
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Empty address2 should not throw any error");

        request.setAddress2("Makati Makati");
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Valid address2 should not throw any error");

        accountService.createAccount(request);
    }

    @Test
    @DisplayName("Create account validate account type")
    void createAccountValidateAccountType() {
        setupCreateAccountMocks();

        final AccountCreateRequest request = createAccountCreateRequestObject();
        request.setAccountType(null);

        ApiException apiException = assertThrows(ApiException.class, ()->accountService.createAccount(request));
        assertEquals(ApiException.ACCOUNT_TYPE_REQUIRED, apiException.getMessage(),
                "No account type should throw error");

        request.setAccountType(AccountType.Savings.getType());
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Savings account type should not throw any error");
        request.setAccountType(AccountType.Checking.getType());
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Y account type should not throw any error");
        request.setAccountType(AccountType.Y.getType());
        assertDoesNotThrow(()->accountService.createAccount(request),
                "Checking account type should not throw any error");

        request.setAccountType("Hekalkka");
        apiException = assertThrows(ApiException.class,()->accountService.createAccount(request));
        assertEquals(ApiException.ACCOUNT_TYPE_NOT_VALID, apiException.getMessage(),
                "Invalid account type should throw error");

    }


    private void setupCreateAccountMocks() {
        final Account account = new Account();
        account.setId(1L);
        when(accountMapper.accountDataToAccount(any(AccountData.class)))
                .thenReturn(account);

        when(accountMapper.accountCreateRequestToAccountData(any(AccountCreateRequest.class)))
                .thenReturn(new AccountData());

        when(accountRepository.save(any(Account.class)))
                .thenReturn(account);
    }

    private AccountCreateRequest createAccountCreateRequestObject() {
        final AccountCreateRequest request = new AccountCreateRequest();
        request.setCustomerName("hello");
        request.setAddress1("Address1");
        request.setAddress2("address2");
        request.setAccountType(AccountType.Savings.getType());
        request.setCustomerMobile("mobile123");
        request.setCustomerEmail("test@gmail.com");
        return request;
    }

}

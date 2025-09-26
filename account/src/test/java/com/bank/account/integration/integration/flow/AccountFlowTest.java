package com.bank.account.integration.integration.flow;

import com.bank.account.config.RestControllerPathConfig;
import com.bank.account.constant.ApiMessageConstant;
import com.bank.account.entity.Account;
import com.bank.account.enums.AccountType;
import com.bank.account.exception.ApiException;
import com.bank.account.repo.AccountRepository;
import com.bank.account.rest.client.TransactionRestClient;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountCreateResponse;
import com.bank.account.rest.response.account.AccountGetResponse;
import com.bank.account.rest.response.commons.ApiErrorResponse;
import com.bank.account.rest.response.transaction.SavingsResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AccountFlowTest {
    @Autowired
    private RestControllerPathConfig restControllerPathConfig;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountRepository accountRepository;

    @MockitoBean
    private TransactionRestClient transactionRestClient;

    private String basePath;

    @BeforeEach
    void init(){
        basePath = restControllerPathConfig.getAccount().getBasePath()  ;
    }


    @Test
    @DisplayName("Create account flow should reflect on database")
    void createAccountFlowShouldReflectOnDatabase() throws Exception {
        final String body = objectMapper.writeValueAsString(createAccountCreateRequestObject());

        final String response = mockMvc.perform(post(basePath).content(body).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        final AccountCreateResponse createResponse = objectMapper.readValue(response, AccountCreateResponse.class);
        assertEquals(HttpStatus.CREATED.value(), createResponse.getTransactionStatusCode());
        assertEquals(ApiMessageConstant.CUSTOMER_CREATED, createResponse.getTransactionStatusDescription());

    }


    @Test
    @DisplayName("Get account flow should return the existing account")
    void getAccountFlowShouldReturnExistingAccount() throws Exception {
        Mockito.when(transactionRestClient.getSavings(Mockito.any()))
                .thenReturn(ResponseEntity.ok(new ArrayList<>()));

        final Account account = accountRepository.save(createAccountObject());

        final String path = String.format("%s/%s",basePath, account.getId());
        final String response = mockMvc.perform(get(path))
                .andExpect(status().isFound())
                .andReturn().getResponse().getContentAsString();

        final AccountGetResponse createResponse = objectMapper.readValue(response, AccountGetResponse.class);
        assertEquals(account.getId(), createResponse.getCustomerNumber());
        assertEquals(account.getName(), createResponse.getCustomerName());
        assertEquals(account.getMobile(), createResponse.getCustomerMobile());
        assertEquals(account.getAddress1(), createResponse.getAddress1());
        assertEquals(account.getAddress2(), createResponse.getAddress2());
        assertEquals(HttpStatus.FOUND.value(), createResponse.getTransactionStatusCode());
        assertEquals(ApiMessageConstant.CUSTOMER_FOUND, createResponse.getTransactionStatusDescription());
    }


    @Test
    @DisplayName("Test error response")
    void testErrorResponse() throws Exception {
        final String path = String.format("%s/61",basePath);
        final String response = mockMvc.perform(get(path))
                .andExpect(status().isNotFound())
                .andReturn().getResponse().getContentAsString();

        final ApiErrorResponse errorResponse = objectMapper.readValue(response,ApiErrorResponse.class);
        assertEquals(HttpStatus.NOT_FOUND.value(), errorResponse.getTransactionStatusCode());
        assertEquals(ApiException.CUSTOMER_NOT_FOUND, errorResponse.getTransactionStatusDescription());
    }

    private AccountCreateRequest createAccountCreateRequestObject() {
        final AccountCreateRequest request = new AccountCreateRequest();
        request.setCustomerName("hello");
        request.setAddress1("Address1");
        request.setAddress2("address2");
        request.setAccountType(AccountType.Savings);
        request.setCustomerMobile("mobile123");
        request.setCustomerEmail("test@gmail.com");
        return request;
    }

    private Account createAccountObject() {
        final Account account = new Account();
        account.setName("hello");
        account.setAddress1("Address1");
        account.setAddress2("address2");
        account.setAccountType(AccountType.Savings.getType());
        account.setMobile("mobile123");
        account.setEmail("test@gmail.com");
        return account;
    }
}

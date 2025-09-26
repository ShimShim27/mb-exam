package com.bank.account.integration.integration.flow;

import com.bank.account.config.RestControllerPathConfig;
import com.bank.account.constant.ApiMessage;
import com.bank.account.entity.Account;
import com.bank.account.repo.AccountRepository;
import com.bank.account.rest.request.account.AccountCreateRequest;
import com.bank.account.rest.response.account.AccountCreateResponse;
import com.bank.account.rest.response.account.AccountGetResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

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

    private String basePath;

    @BeforeEach
    void init(){
        basePath = restControllerPathConfig.getAccount().getBasePath()  ;
    }


    @Test
    @DisplayName("Create account flow should reflect on database")
    void createAccountFlowShouldReflectOnDatabase() throws Exception {
        final AccountCreateRequest accountCreateRequest = new AccountCreateRequest();

        final String body = objectMapper.writeValueAsString(accountCreateRequest);

        final String response = mockMvc.perform(post(basePath).content(body).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        final AccountCreateResponse createResponse = objectMapper.readValue(response, AccountCreateResponse.class);
        assertEquals(HttpStatus.CREATED.value(), createResponse.getTransactionStatusCode());
        assertEquals(ApiMessage.CUSTOMER_CREATED, createResponse.getTransactionStatusDescription());

    }


    @Test
    @DisplayName("Get account flow should return the existing account")
    void getAccountFlowShouldReturnExistingAccount() throws Exception {
        Account account = new Account();
        account = accountRepository.save(account);

        final String path = String.format("%s/%s",basePath, account.getId());
        final String response = mockMvc.perform(get(path))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        final AccountGetResponse createResponse = objectMapper.readValue(response, AccountGetResponse.class);
        assertEquals(account.getId(), createResponse.getCustomerNumber());
        assertEquals(account.getName(), createResponse.getCustomerName());
        assertEquals(account.getMobile(), createResponse.getCustomerMobile());
        assertEquals(account.getAddress1(), createResponse.getAddress1());
        assertEquals(account.getAddress2(), createResponse.getAddress2());
        assertEquals(HttpStatus.FOUND.value(), createResponse.getTransactionStatusCode());
        assertEquals(ApiMessage.CUSTOMER_FOUND, createResponse.getTransactionStatusDescription());
    }
}

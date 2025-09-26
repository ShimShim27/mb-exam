package com.bank.account.config;

import com.bank.account.rest.client.TransactionRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class RestClientConfig {
    @Autowired
    private RestControllerPathConfig restControllerPathConfig;

    @Bean
    public TransactionRestClient transactionRestClient() {
        final RestClient restClient = createRestClient(restControllerPathConfig.getTransaction().getBasePath());
        return HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build()
                .createClient(TransactionRestClient.class);
    }

    private RestClient createRestClient(final String baseUrl) {
        return RestClient.builder()
                .baseUrl(baseUrl).build();
    }
}

package com.obnimi.ceramics.clients.cdek.config.WebClient;

import com.obnimi.ceramics.clients.cdek.filter.CdekAuthFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.unit.DataSize;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class CDEKWebClient {

    @Value("${cdek.base-url}")
    private String baseUrl;


    @Bean("cdekWebClient")
    public WebClient cdekWebClient() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Bean("cdekWebClientAuth")
    public WebClient cdekWebClientAuth(CdekAuthFilter cdekAuthFilter) {
        final int size = (int) DataSize.ofMegabytes(20).toBytes();

        return WebClient.builder()
                .codecs(configurer -> configurer
                        .defaultCodecs()
                        .maxInMemorySize(size))
                .baseUrl(baseUrl)
                .filter(cdekAuthFilter)
                .build();
    }
}

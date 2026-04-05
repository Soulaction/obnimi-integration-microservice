package com.obnimi.ceramics.clients.cdek.service;

import com.obnimi.ceramics.clients.cdek.dto.CDEKDeliveryPoints;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Slf4j
@Service
public class CDEKService {

    @Value("${cdek.countOffices}")
    private String countOffices;
    private final WebClient cdekWebClientAuth;

    public CDEKService(@Qualifier("cdekWebClientAuth") WebClient cdekWebClientAuth) {
        this.cdekWebClientAuth = cdekWebClientAuth;
    }


    @Transactional
    public List<CDEKDeliveryPoints> getAllOffices() {
        return cdekWebClientAuth.get()
                .uri(uriBuilder ->
                        uriBuilder
                                .path("/deliverypoints")
                                .queryParam("size", countOffices)
                                .build()
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CDEKDeliveryPoints>>() {})
                .block();
    }
}

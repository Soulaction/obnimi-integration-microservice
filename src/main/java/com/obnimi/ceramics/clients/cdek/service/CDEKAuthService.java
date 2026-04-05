package com.obnimi.ceramics.clients.cdek.service;

import com.obnimi.ceramics.clients.cdek.dto.CDEKTokenResponse;
import jdk.jfr.ContentType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;

@Service
@Slf4j
public class CDEKAuthService {

    private final WebClient webClient;

    @Value("${cdek.oauth.client-id}")
    private String clientId;

    @Value("${cdek.oauth.client-secret}")
    private String clientSecret;

    private String accessToken;
    private Instant tokenExpiration;

    public CDEKAuthService(@Qualifier("cdekWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> getAccessToken() {
        return Mono.defer(() -> {
            if (accessToken != null
                    && tokenExpiration != null
                    && Instant.now().isBefore(tokenExpiration.minusSeconds(300))
            ) {
                return Mono.just(accessToken);
            }

            return requestNewTokenReactive();
        });
    }

    private Mono<String> requestNewTokenReactive() {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("grant_type", "client_credentials");
        formData.add("client_id", clientId);
        formData.add("client_secret", clientSecret);

        return webClient
                .post()
                .uri(uriBuilder -> uriBuilder.path("/oauth/token").build())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .bodyValue(formData)
                .retrieve()
                .bodyToMono(CDEKTokenResponse.class)
                .doOnNext(response -> {
                    this.accessToken = response.getAccessToken();
                    this.tokenExpiration = Instant.now().plusSeconds(response.getExpiresIn());
                })
                .map(CDEKTokenResponse::getAccessToken)
                .onErrorResume(WebClientResponseException.class, e -> {
                    log.error("CDEK auth error: {}", e.getMessage());
                    return Mono.error(new RuntimeException("Auth failed", e));
                });
    }
}

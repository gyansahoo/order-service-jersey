package com.example.orderservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class DownstreamApiClient {
    private static final String DOWNSTREAM_API_ERROR = "Downstream API error: ";
    private static final String ERROR_CALLING_DOWNSTREAM_API = "Error calling downstream API: ";
    @Value("${downstream.api.base-url}")
    private String downstreamApiBaseUrl;
    @Value("${downstream.api.timeout}")
    private int downstreamApiTimeout;
    private final WebClient downstreamWebClient;

    public <T> Mono<T> fetchData(String path, Class<T> responseType) {
        log.info("Fetching data from downstream API: {}{}", downstreamApiBaseUrl, path);
        return downstreamWebClient.get()
                .uri(downstreamApiBaseUrl + path)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> clientResponse.bodyToMono(responseType)
                                .map(error -> new RuntimeException(DOWNSTREAM_API_ERROR + error))
                )
                .bodyToMono(responseType)
                .timeout(Duration.ofSeconds(downstreamApiTimeout))
                .doOnError(error -> log.error(ERROR_CALLING_DOWNSTREAM_API, error.getMessage()));
    }

    public <T> Mono<T> postData(String path, Object requestBody, Class<T> responseType) {
        log.info("Posting data to downstream API: {}{}", downstreamApiBaseUrl, path);
        return downstreamWebClient.post()
                .uri(downstreamApiBaseUrl + path)
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> clientResponse.bodyToMono(responseType)
                                .map(error -> new RuntimeException(DOWNSTREAM_API_ERROR + error))
                )
                .bodyToMono(responseType)
                .timeout(Duration.ofSeconds(downstreamApiTimeout))
                .doOnError(error -> log.error(ERROR_CALLING_DOWNSTREAM_API, error.getMessage()));
    }
}

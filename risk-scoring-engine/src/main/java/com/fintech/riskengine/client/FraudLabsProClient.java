package com.fintech.riskengine.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * Client for interacting with FraudLabsPro API via RapidAPI.
 * <p>
 * This client checks for potential fraud based on IP, email, and other transaction details.
 * </p>
 */
@Component
public class FraudLabsProClient {

    private final WebClient webClient;

    @Value("${rapidapi.key}")
    private String rapidApiKey;

    @Value("${rapidapi.host}")
    private String rapidApiHost;

    /**
     * Constructor initializing the WebClient.
     *
     * @param webClientBuilder Spring's WebClient.Builder
     */
    public FraudLabsProClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://fraudlabspro.p.rapidapi.com").build();
    }

    /**
     * Screens an order/transaction for fraud.
     *
     * @param ip The IP address of the user.
     * @param email The email address of the user.
     * @return A generic Object for now (JSON response). Should be typed in real impl.
     */
    public Mono<String> screenOrder(String ip, String email) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/order/screen")
                        .queryParam("ip", ip)
                        .queryParam("email", email)
                        .build())
                .header("X-RapidAPI-Key", rapidApiKey)
                .header("X-RapidAPI-Host", rapidApiHost)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(e -> {
                    // Log error and return fallback/empty
                    return Mono.just("{}");
                });
    }
}

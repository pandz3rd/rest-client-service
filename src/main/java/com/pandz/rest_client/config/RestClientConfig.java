package com.pandz.rest_client.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Value("${url.space.service}")
    private String urlSpaceService;

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
            .baseUrl(urlSpaceService)
            .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
            .build();
    }
}

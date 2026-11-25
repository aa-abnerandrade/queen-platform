package com.devtoys.queenplatform.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class OpenMeteoWatherApi {

  @Bean
  WebClient openMeteoWebClient(WebClient.Builder webClientBuilder) {
    return webClientBuilder
        .baseUrl("${client.openmeteo.weather-api.url}")
        .build();
  }

}

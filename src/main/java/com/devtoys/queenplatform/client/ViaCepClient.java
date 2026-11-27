package com.devtoys.queenplatform.client;

import com.devtoys.queenplatform.model.ProviderAddress;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Configuration
public class ViaCepClient {
  static final String BASE_URL = "viacep.com.br/ws";
  static WebClient webClient;

  @Bean
  public WebClient ViaCepClient(WebClient.Builder builder) {
    this.webClient = builder.baseUrl(BASE_URL).build();
    return webClient;
  }

  @GetMapping
  public Mono<ProviderAddress> getDataByCep(String cep) {
    return webClient.get()
      .uri("/" + cep + "/json/")
      .retrieve()
      .bodyToMono(ProviderAddress.class);
  }

}

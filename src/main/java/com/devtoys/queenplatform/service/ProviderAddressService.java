package com.devtoys.queenplatform.service;

import com.devtoys.queenplatform.client.ViaCepClient;
import com.devtoys.queenplatform.model.ProviderAddress;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class ProviderAddressService {
  ViaCepClient viaCepClient;
  static ObjectMapper objectMapper;

  public Mono<ProviderAddress> getProviderAddress(String cep) {
    return viaCepClient.getDataByCep(cep);
  }
}

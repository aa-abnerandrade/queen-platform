package com.devtoys.queenplatform.controller;

import com.devtoys.queenplatform.model.ProviderAddress;
import com.devtoys.queenplatform.service.ProviderAddressService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@AllArgsConstructor
@RequestMapping("/provider-address")
public class ProviderAddressController {
  ProviderAddressService providerAddressService;

  @GetMapping("/{cep}")
  public ResponseEntity<Mono<ProviderAddress>> getProviderAddress(@PathVariable String cep) {
    Mono<ProviderAddress> providerAddress = providerAddressService.getProviderAddress(cep);
    return ResponseEntity.ok().body(providerAddress);
  }



}

package com.devtoys.queenplatform.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Provider {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private String name;

  private String description;

  private String logoUrl;

  @Transient
  private ProviderAddress providerAddress;

  @Enumerated(EnumType.STRING)
  private TypeProvider typeProvider;

  @OneToMany(mappedBy = "provider")
  @JsonManagedReference
  private List<Offering> offerings;


public Provider(String name, String description, String logoUrl, TypeProvider typeProvider) {
    this.name = name;
    this.description = description;
    this.logoUrl = logoUrl;
    this.providerAddress = new ProviderAddress();
    this.typeProvider = typeProvider;
    this.offerings = new ArrayList<>();
  }

}

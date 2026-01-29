package com.leads.microcube.testproject.command;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateClientRequest {

  @NotBlank(message = "Client name is required")
  @JsonProperty("clientName")
  private String clientName;

  @Valid
  @JsonProperty("clientDetails")
  private ClientDetailsCommand clientDetails;

  @Valid
  @JsonProperty("addresses")
  private List<AddressCommand> addresses = new ArrayList<>();

  @Valid
  @JsonProperty("accounts")
  private List<AccountCommand> accounts = new ArrayList<>();

}

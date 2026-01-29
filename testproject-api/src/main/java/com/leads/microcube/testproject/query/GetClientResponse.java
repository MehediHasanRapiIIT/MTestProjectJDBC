package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetClientResponse {
  @JsonProperty("clientId")
  private Long clientId;

  @JsonProperty("clientName")
  private String clientName;

  @JsonProperty("clientDetails")
  private ClientDetailsQuery clientDetails;

  @JsonProperty("addresses")
  private List<AddressQuery> addresses = new ArrayList<>();

  @JsonProperty("accounts")
  private List<AccountQuery> accounts = new ArrayList<>();

  @JsonProperty("recordUserId")
  private String recordUserId;

  @JsonProperty("recordDate")
  private LocalDate recordDate;
}

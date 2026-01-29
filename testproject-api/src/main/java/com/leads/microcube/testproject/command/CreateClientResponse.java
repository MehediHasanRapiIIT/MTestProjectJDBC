package com.leads.microcube.testproject.command;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateClientResponse {
  @JsonProperty("clientId")
  private Long clientId;

  @JsonProperty("message")
  private String message;

  @JsonProperty("status")
  private String status;


  public CreateClientResponse() {
  }

  public CreateClientResponse(Long clientId, String message) {
    this.clientId = clientId;
    this.message = message;
    this.status = "SUCCESS";
  }

  public CreateClientResponse(Long clientId, String message, String status) {
    this.clientId = clientId;
    this.message = message;
    this.status = status;
  }
}

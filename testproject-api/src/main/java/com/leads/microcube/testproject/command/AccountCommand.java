package com.leads.microcube.testproject.command;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AccountCommand {
  @NotNull(message = "Office ID is required")
  @JsonProperty("officeId")
  private Integer officeId;

  @JsonProperty("accountTitle")
  private String accountTitle;

  @JsonProperty("accountOpenDate")
  private LocalDate accountOpenDate;

  @JsonProperty("effectiveDate")
  private LocalDate effectiveDate;

  @JsonProperty("expiryDate")
  private LocalDate expiryDate;

  @Positive(message = "Limit amount must be positive")
  @JsonProperty("limitAmount")
  private BigDecimal limitAmount;

  @JsonProperty("entityId")
  private String entityId; // I=Islamic, C=Conventional

}

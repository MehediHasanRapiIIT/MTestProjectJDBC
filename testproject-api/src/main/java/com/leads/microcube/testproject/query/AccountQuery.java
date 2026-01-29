package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class AccountQuery {
  @JsonProperty("officeId")
  private Integer officeId;
  @JsonProperty("accountSerial")
  private Long accountSerial;
  @JsonProperty("accountNumber")
  private String accountNumber;
  @JsonProperty("accountTitle")
  private String accountTitle;
  @JsonProperty("accountOpenDate")
  private LocalDate accountOpenDate;
  @JsonProperty("effectiveDate")
  private LocalDate effectiveDate;
  @JsonProperty("expiryDate")
  private LocalDate expiryDate;
  @JsonProperty("limitAmount")
  private BigDecimal limitAmount;
  @JsonProperty("entityId")
  private String entityId;
}

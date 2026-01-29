package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DivisionDTO {
  @JsonProperty("divisionId")
  private Long divisionId;
  @JsonProperty("divisionName")
  private String divisionName;
  @JsonProperty("countryId")
  private Long countryId;
}

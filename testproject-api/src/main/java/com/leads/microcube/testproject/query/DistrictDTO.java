package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DistrictDTO {

  @JsonProperty("districtId")
  private Long districtId;
  @JsonProperty("districtName")
  private String districtName;
  @JsonProperty("divisionId")
  private Long divisionId;
}

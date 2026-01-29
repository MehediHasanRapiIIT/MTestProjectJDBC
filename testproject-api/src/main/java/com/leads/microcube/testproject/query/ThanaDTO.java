package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ThanaDTO {
  @JsonProperty("thanaId")
  private Long thanaId;
  @JsonProperty("thanaName")
  private String thanaName;
  @JsonProperty("districtId")
  private Long districtId;
}

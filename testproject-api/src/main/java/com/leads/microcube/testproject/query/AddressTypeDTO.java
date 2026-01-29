package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressTypeDTO {
  @JsonProperty("addressTypeId")
  private Long addressTypeId;
  @JsonProperty("addressTypeName")
  private String addressTypeName;
}

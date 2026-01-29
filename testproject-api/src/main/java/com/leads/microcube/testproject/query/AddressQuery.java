package com.leads.microcube.testproject.query;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressQuery {
  @JsonProperty("address")
  private String address;
  @JsonProperty("addressTypeId")
  private Long addressTypeId;
  @JsonProperty("addressTypeName")
  private String addressTypeName;
  @JsonProperty("countryId")
  private Long countryId;
  @JsonProperty("countryName")
  private String countryName;
  @JsonProperty("divisionId")
  private Long divisionId;
  @JsonProperty("divisionName")
  private String divisionName;
  @JsonProperty("districtId")
  private Long districtId;
  @JsonProperty("districtName")
  private String districtName;
  @JsonProperty("thanaId")
  private Long thanaId;
  @JsonProperty("thanaName")
  private String thanaName;
  @JsonProperty("city")
  private String city;
  @JsonProperty("zipCode")
  private String zipCode;
  @JsonProperty("mobileNo")
  private String mobileNo;
  @JsonProperty("email")
  private String email;
}

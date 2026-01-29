package com.leads.microcube.testproject.command;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressCommand {

  @JsonProperty("address")
  private String address;

  @JsonProperty("addressTypeId")
  private Long addressTypeId;

  @JsonProperty("countryId")
  private Long countryId;

  @JsonProperty("divisionId")
  private Long divisionId;

  @JsonProperty("districtId")
  private Long districtId;

  @JsonProperty("thanaId")
  private Long thanaId;

  @JsonProperty("city")
  private String city;

  @JsonProperty("zipCode")
  private String zipCode;

  @JsonProperty("mobileNo")
  private String mobileNo;

  @Email(message = "Invalid email format")
  @JsonProperty("email")
  private String email;
}

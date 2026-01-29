package com.leads.microcube.testproject.controller;

import com.leads.microcube.testproject.contract.LookupService;
import com.leads.microcube.testproject.query.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lookup")
// Configure appropriately in production
public class LookupController {

  private final LookupService lookupService;

  public LookupController(LookupService lookupService) {
    this.lookupService = lookupService;
  }


  @GetMapping("/countries")
  public ResponseEntity<List<CountryDTO>> getCountries() {
    return ResponseEntity.ok(lookupService.getAllCountries());
  }


  @GetMapping("/divisions/{countryId}")
  public ResponseEntity<List<DivisionDTO>> getDivisions(
    @PathVariable Long countryId) {
    return ResponseEntity.ok(lookupService.getDivisionsByCountry(countryId));
  }



  @GetMapping("/districts/{divisionId}")
  public ResponseEntity<List<DistrictDTO>> getDistricts(
    @PathVariable Long divisionId) {
    return ResponseEntity.ok(lookupService.getDistrictsByDivision(divisionId));
  }



  @GetMapping("/thanas/{districtId}")
  public ResponseEntity<List<ThanaDTO>> getThanas(
    @PathVariable Long districtId) {
    return ResponseEntity.ok(lookupService.getThanasByDistrict(districtId));
  }


  @GetMapping("/address-types")
  public ResponseEntity<List<AddressTypeDTO>> getAddressTypes() {
    return ResponseEntity.ok(lookupService.getAllAddressTypes());
  }
}

package com.leads.microcube.testproject.implementation;

import com.leads.microcube.testproject.contract.LookupService;
import com.leads.microcube.testproject.query.*;
import com.leads.microcube.testproject.repository.LookupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LookupServiceImpl implements LookupService {
  private final LookupRepository lookupRepository;

  public LookupServiceImpl(LookupRepository lookupRepository) {
    this.lookupRepository = lookupRepository;
  }

  @Override
  public List<CountryDTO> getAllCountries() {
    return lookupRepository.getAllCountries();
  }

  @Override
  public List<DivisionDTO> getDivisionsByCountry(Long countryId) {
    return lookupRepository.getDivisionsByCountry(countryId);
  }

  @Override
  public List<DistrictDTO> getDistrictsByDivision(Long divisionId) {
    return lookupRepository.getDistrictsByDivision(divisionId);
  }

  @Override
  public List<ThanaDTO> getThanasByDistrict(Long districtId) {
    return lookupRepository.getThanasByDistrict(districtId);
  }

  @Override
  public List<AddressTypeDTO> getAllAddressTypes() {
    return lookupRepository.getAllAddressTypes();
  }
}

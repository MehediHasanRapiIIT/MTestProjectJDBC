package com.leads.microcube.testproject.contract;


import com.leads.microcube.testproject.query.*;

import java.util.List;

public interface LookupService {

  List<CountryDTO> getAllCountries();

  List<DivisionDTO> getDivisionsByCountry(Long countryId);

  List<DistrictDTO> getDistrictsByDivision(Long divisionId);

  List<ThanaDTO> getThanasByDistrict(Long districtId);

  List<AddressTypeDTO> getAllAddressTypes();
}

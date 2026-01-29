package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.query.*;
import oracle.jdbc.OracleTypes;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LookupRepository {

  private final JdbcTemplate jdbcTemplate;

  public LookupRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public List<CountryDTO> getAllCountries() {
    return jdbcTemplate.execute(
        "{call pkg_lookup_mehedi.get_countries(?)}",
        (CallableStatementCallback<List<CountryDTO>>) cs -> {
          cs.registerOutParameter(1, OracleTypes.CURSOR);
          cs.execute();
          List<CountryDTO> countries = new ArrayList<>();
          try (ResultSet rs = (ResultSet) cs.getObject(1)) {
            while (rs.next()) {
              countries.add(new CountryDTO(
                  rs.getLong("COUNTRY_ID"),
                  rs.getString("COUNTRY_NAME")));
            }
          }
          return countries;
        });
  }

  public List<DivisionDTO> getDivisionsByCountry(Long countryId) {
    return jdbcTemplate.execute(
        connection -> {
          CallableStatement cs = connection.prepareCall(
              "{call pkg_lookup_mehedi.get_divisions(?, ?)}");
          cs.setLong(1, countryId);
          cs.registerOutParameter(2, OracleTypes.CURSOR);
          return cs;
        },
        (CallableStatementCallback<List<DivisionDTO>>) cs -> {
          cs.execute();
          List<DivisionDTO> divisions = new ArrayList<>();
          try (ResultSet rs = (ResultSet) cs.getObject(2)) {
            while (rs.next()) {
              divisions.add(new DivisionDTO(
                  rs.getLong("DIVISION_ID"),
                  rs.getString("DIVISION_NAME"),
                  rs.getLong("COUNTRY_ID")));
            }
          }
          return divisions;
        });
  }

  public List<DistrictDTO> getDistrictsByDivision(Long divisionId) {
    return jdbcTemplate.execute(
        connection -> {
          CallableStatement cs = connection.prepareCall(
              "{call pkg_lookup_mehedi.get_districts(?, ?)}");
          cs.setLong(1, divisionId);
          cs.registerOutParameter(2, OracleTypes.CURSOR);
          return cs;
        },
        (CallableStatementCallback<List<DistrictDTO>>) cs -> {
          cs.execute();
          List<DistrictDTO> districts = new ArrayList<>();
          try (ResultSet rs = (ResultSet) cs.getObject(2)) {
            while (rs.next()) {
              districts.add(new DistrictDTO(
                  rs.getLong("DISTRICT_ID"),
                  rs.getString("DISTRICT_NAME"),
                  rs.getLong("DIVISION_ID")));
            }
          }
          return districts;
        });
  }

  public List<ThanaDTO> getThanasByDistrict(Long districtId) {
    return jdbcTemplate.execute(
        connection -> {
          CallableStatement cs = connection.prepareCall(
              "{call pkg_lookup_mehedi.get_thanas(?, ?)}");
          cs.setLong(1, districtId);
          cs.registerOutParameter(2, OracleTypes.CURSOR);
          return cs;
        },
        (CallableStatementCallback<List<ThanaDTO>>) cs -> {
          cs.execute();
          List<ThanaDTO> thanas = new ArrayList<>();
          try (ResultSet rs = (ResultSet) cs.getObject(2)) {
            while (rs.next()) {
              thanas.add(new ThanaDTO(
                  rs.getLong("THANA_ID"),
                  rs.getString("THANA_NAME"),
                  rs.getLong("DISTRICT_ID")));
            }
          }
          return thanas;
        });
  }

  public List<AddressTypeDTO> getAllAddressTypes() {
    return jdbcTemplate.execute(
        "{call pkg_lookup_mehedi.get_address_types(?)}",
        (CallableStatementCallback<List<AddressTypeDTO>>) cs -> {
          cs.registerOutParameter(1, OracleTypes.CURSOR);
          cs.execute();
          List<AddressTypeDTO> types = new ArrayList<>();
          try (ResultSet rs = (ResultSet) cs.getObject(1)) {
            while (rs.next()) {
              types.add(new AddressTypeDTO(
                  rs.getLong("ADDR_TYPE_ID"),
                  rs.getString("ADDR_TYPE_NM")));
            }
          }
          return types;
        });
  }
}

package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.query.AddressQuery;
import oracle.jdbc.OracleTypes;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AddressDetailsRepository {

  private final JdbcTemplate jdbcTemplate;

  public AddressDetailsRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public void saveAddress(
      Long clientId,
      String address,
      Long addressTypeId,
      Long countryId,
      Long divisionId,
      Long districtId,
      Long thanaId,
      String city,
      String zipCode,
      String mobileNo,
      String email,
      String recordUserId) {

    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_md_address_mehedi.insert_address(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
      cs.setLong(1, clientId);
      cs.setString(2, address);
      cs.setObject(3, addressTypeId);
      cs.setObject(4, countryId);
      cs.setObject(5, divisionId);
      cs.setObject(6, districtId);
      cs.setObject(7, thanaId);
      cs.setString(8, city);
      cs.setString(9, zipCode);
      cs.setString(10, mobileNo);
      cs.setString(11, email);
      cs.setString(12, recordUserId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public void updateAddress(
      Long clientId,
      Long addressTypeId,
      String address,
      Long countryId,
      Long divisionId,
      Long districtId,
      Long thanaId,
      String city,
      String zipCode,
      String mobileNo,
      String email,
      String recordUserId) {

    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_md_address_mehedi.update_address(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
      cs.setLong(1, clientId);
      cs.setObject(2, addressTypeId);
      cs.setString(3, address);
      cs.setObject(4, countryId);
      cs.setObject(5, divisionId);
      cs.setObject(6, districtId);
      cs.setObject(7, thanaId);
      cs.setString(8, city);
      cs.setString(9, zipCode);
      cs.setString(10, mobileNo);
      cs.setString(11, email);
      cs.setString(12, recordUserId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public void deleteAddress(Long clientId, Long addressTypeId) {
    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_md_address_mehedi.delete_address(?, ?)}");
      cs.setLong(1, clientId);
      cs.setLong(2, addressTypeId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public List<AddressQuery> getAddressesByClientId(Long clientId) {
    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_md_address_mehedi.get_addresses(?, ?)}");
      cs.setLong(1, clientId);
      cs.registerOutParameter(2, OracleTypes.CURSOR);
      return cs;
    }, (CallableStatementCallback<List<AddressQuery>>) cs -> {
      cs.execute();
      List<AddressQuery> addresses = new ArrayList<>();
      try (ResultSet rs = (ResultSet) cs.getObject(2)) {
        while (rs.next()) {
          AddressQuery address = new AddressQuery();
          address.setAddress(rs.getString("ADDRESS"));
          address.setAddressTypeId(rs.getLong("ADDR_TYPE_ID"));
          address.setAddressTypeName(rs.getString("ADDR_TYPE_NM"));
          address.setCountryId(rs.getLong("COUNTRY_ID"));
          address.setCountryName(rs.getString("COUNTRY_NAME"));
          address.setDivisionId(rs.getLong("DIVISION_ID"));
          address.setDivisionName(rs.getString("DIVISION_NAME"));
          address.setDistrictId(rs.getLong("DISTRICT_ID"));
          address.setDistrictName(rs.getString("DISTRICT_NAME"));
          address.setThanaId(rs.getLong("THANA_ID"));
          address.setThanaName(rs.getString("THANA_NAME"));
          address.setCity(rs.getString("CITY"));
          address.setZipCode(rs.getString("ZIP_CODE"));
          address.setMobileNo(rs.getString("MOBILE_NO"));
          address.setEmail(rs.getString("EMAIL"));
          addresses.add(address);
        }
      }
      return addresses;
    });
  }
}

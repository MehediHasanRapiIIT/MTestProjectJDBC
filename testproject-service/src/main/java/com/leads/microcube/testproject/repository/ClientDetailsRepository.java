package com.leads.microcube.testproject.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.CallableStatementCallback;
import com.leads.microcube.testproject.query.ClientDetailsQuery;

import java.time.LocalDate;
import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.ResultSet;
import oracle.jdbc.OracleTypes;
import java.sql.Types;

@Repository
public class ClientDetailsRepository {
  private final JdbcTemplate jdbcTemplate;

  public ClientDetailsRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public void saveClientDetails(
      Long clientId,
      String fatherName,
      String motherName,
      String gender,
      LocalDate dateOfBirth,
      String maritalStatus,
      String spouseName,
      String nid,
      String recordUserId) {

    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_details_mehedi.save_client_details(?, ?, ?, ?, ?, ?, ?, ?, ?)}");
      cs.setLong(1, clientId);
      cs.setString(2, fatherName);
      cs.setString(3, motherName);
      cs.setString(4, gender);
      cs.setDate(5, dateOfBirth != null ? Date.valueOf(dateOfBirth) : null);
      cs.setString(6, maritalStatus);
      cs.setString(7, spouseName);
      cs.setString(8, nid);
      cs.setString(9, recordUserId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public ClientDetailsQuery getClientDetails(Long clientId) {
    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_details_mehedi.get_client_details(?, ?)}");
      cs.setLong(1, clientId);
      cs.registerOutParameter(2, OracleTypes.CURSOR);
      return cs;
    }, (CallableStatementCallback<ClientDetailsQuery>) cs -> {
      cs.execute();
      try (ResultSet rs = (ResultSet) cs.getObject(2)) {
        if (rs.next()) {
          return new ClientDetailsQuery(
              rs.getString("FATHER_NAME"),
              rs.getString("MOTHER_NAME"),
              rs.getString("GENDER"),
              rs.getDate("DATE_OF_BIRTH") != null ? rs.getDate("DATE_OF_BIRTH").toLocalDate() : null,
              rs.getString("MARITAL_STATUS"),
              rs.getString("SPOUSE_NAME"),
              rs.getString("NID"));
        }
      }
      return null;
    });
  }
}

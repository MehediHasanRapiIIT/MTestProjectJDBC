package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.query.AccountQuery;
import oracle.jdbc.OracleTypes;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AccountDetailsRepository {

  private final JdbcTemplate jdbcTemplate;

  public AccountDetailsRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public Long createAccount(
      Integer officeId,
      Long clientId,
      String accountTitle,
      LocalDate accountOpenDate,
      LocalDate effectiveDate,
      LocalDate expiryDate,
      BigDecimal limitAmount,
      String entityId,
      String recordUserId) {

    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_ac_mehedi.create_account(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
      cs.setInt(1, officeId);
      cs.setLong(2, clientId);
      cs.setString(3, accountTitle);
      cs.setDate(4, accountOpenDate != null ? Date.valueOf(accountOpenDate) : null);
      cs.setDate(5, effectiveDate != null ? Date.valueOf(effectiveDate) : null);
      cs.setDate(6, expiryDate != null ? Date.valueOf(expiryDate) : null);
      cs.setBigDecimal(7, limitAmount);
      cs.setString(8, entityId);
      cs.setString(9, recordUserId);
      cs.registerOutParameter(10, Types.NUMERIC);
      return cs;
    }, (CallableStatementCallback<Long>) cs -> {
      cs.execute();
      return cs.getLong(10);
    });
  }

  public void updateAccount(
      Integer officeId,
      Long accountSerial,
      Long clientId,
      String accountTitle,
      LocalDate accountOpenDate,
      LocalDate effectiveDate,
      LocalDate expiryDate,
      BigDecimal limitAmount,
      String entityId,
      String recordUserId) {

    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_ac_mehedi.update_account(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
      cs.setInt(1, officeId);
      cs.setLong(2, accountSerial);
      cs.setLong(3, clientId);
      cs.setString(4, accountTitle);
      cs.setDate(5, accountOpenDate != null ? Date.valueOf(accountOpenDate) : null);
      cs.setDate(6, effectiveDate != null ? Date.valueOf(effectiveDate) : null);
      cs.setDate(7, expiryDate != null ? Date.valueOf(expiryDate) : null);
      cs.setBigDecimal(8, limitAmount);
      cs.setString(9, entityId);
      cs.setString(10, recordUserId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public void deleteAccount(Integer officeId, Long accountSerial) {
    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_ac_mehedi.delete_account(?, ?)}");
      cs.setInt(1, officeId);
      cs.setLong(2, accountSerial);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public List<AccountQuery> getAccountsByClientId(Long clientId) {
    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_ac_mehedi.get_accounts(?, ?)}");
      cs.setLong(1, clientId);
      cs.registerOutParameter(2, OracleTypes.CURSOR);
      return cs;
    }, (CallableStatementCallback<List<AccountQuery>>) cs -> {
      cs.execute();
      List<AccountQuery> accounts = new ArrayList<>();
      try (ResultSet rs = (ResultSet) cs.getObject(2)) {
        while (rs.next()) {
          AccountQuery account = new AccountQuery();
          account.setOfficeId(rs.getInt("OFFICE_ID"));
          account.setAccountSerial(rs.getLong("ACCOUNT_SERIAL"));
          account.setAccountNumber(rs.getString("ACCOUNT_NUMBER"));
          account.setAccountTitle(rs.getString("ACCOUNT_TITLE"));
          account.setAccountOpenDate(
              rs.getDate("ACCOUNT_OPEN_DATE") != null ? rs.getDate("ACCOUNT_OPEN_DATE").toLocalDate() : null);
          account.setEffectiveDate(
              rs.getDate("EFFECTIVE_DATE") != null ? rs.getDate("EFFECTIVE_DATE").toLocalDate() : null);
          account.setExpiryDate(rs.getDate("EXPIRY_DATE") != null ? rs.getDate("EXPIRY_DATE").toLocalDate() : null);
          account.setLimitAmount(rs.getBigDecimal("LIMIT_AMOUNT"));
          account.setEntityId(rs.getString("ENTITY_ID"));
          accounts.add(account);
        }
      }
      return accounts;
    });
  }
}

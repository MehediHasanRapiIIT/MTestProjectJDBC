package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.query.GetClientResponse;
import oracle.jdbc.OracleTypes;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ClientRepository {

  private final JdbcTemplate jdbcTemplate;

  public ClientRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public Long createClient(String clientName, String recordUserId) {
    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_mehedi.create_mreg_client_mehedi(?, ?, ?)}");
      cs.setString(1, clientName);
      cs.setString(2, recordUserId);
      cs.registerOutParameter(3, Types.NUMERIC);
      return cs;
    }, (CallableStatementCallback<Long>) cs -> {
      cs.execute();
      return cs.getLong(3);
    });
  }

  public String getClientById(Long clientId) {
    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_mehedi.get_client(?, ?)}");
      cs.setLong(1, clientId);
      cs.registerOutParameter(2, Types.VARCHAR);
      return cs;
    }, (CallableStatementCallback<String>) cs -> {
      cs.execute();
      return cs.getString(2);
    });
  }

  public void updateClient(Long clientId, String clientName, String recordUserId) {
    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_mehedi.update_client(?, ?, ?)}");
      cs.setLong(1, clientId);
      cs.setString(2, clientName);
      cs.setString(3, recordUserId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public void deleteClient(Long clientId) {
    jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_mehedi.delete_client(?)}");
      cs.setLong(1, clientId);
      return cs;
    }, (CallableStatementCallback<Boolean>) CallableStatement::execute);
  }

  public List<GetClientResponse> listClients() {
    return jdbcTemplate.execute(connection -> {
      CallableStatement cs = connection.prepareCall(
          "{call pkg_mreg_client_mehedi.get_all_clients(?)}");
      cs.registerOutParameter(1, OracleTypes.CURSOR);
      return cs;
    }, (CallableStatementCallback<List<GetClientResponse>>) cs -> {
      cs.execute();
      List<GetClientResponse> clients = new ArrayList<>();
      try (ResultSet rs = (ResultSet) cs.getObject(1)) {
        while (rs.next()) {
          GetClientResponse client = new GetClientResponse();
          client.setClientId(rs.getLong("CLIENT_ID"));
          client.setClientName(rs.getString("CLIENT_NAME"));
          clients.add(client);
        }
      }
      return clients;
    });
  }
}

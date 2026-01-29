package com.leads.microcube.testproject.contract;

import com.leads.microcube.testproject.command.CreateClientRequest;
import com.leads.microcube.testproject.command.CreateClientResponse;
import com.leads.microcube.testproject.query.GetClientResponse;

import java.util.List;

public interface ClientService {

  CreateClientResponse createClient(CreateClientRequest request);


  GetClientResponse getClientById(Long clientId);


  List<GetClientResponse> getAllClients();


  CreateClientResponse updateClient(Long clientId, CreateClientRequest request);


  void deleteClient(Long clientId);
}

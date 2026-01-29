package com.leads.microcube.testproject.implementation;

import com.leads.microcube.testproject.command.*;
import com.leads.microcube.testproject.contract.ClientService;
import com.leads.microcube.testproject.query.GetClientResponse;
import com.leads.microcube.testproject.repository.AccountDetailsRepository;
import com.leads.microcube.testproject.repository.AddressDetailsRepository;
import com.leads.microcube.testproject.repository.ClientDetailsRepository;
import com.leads.microcube.testproject.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

  private final ClientRepository clientRepository;
  private final ClientDetailsRepository clientDetailsRepository;
  private final AddressDetailsRepository addressDetailsRepository;
  private final AccountDetailsRepository accountDetailsRepository;

  public ClientServiceImpl(
      ClientRepository clientRepository,
      ClientDetailsRepository clientDetailsRepository,
      AddressDetailsRepository addressDetailsRepository,
      AccountDetailsRepository accountDetailsRepository) {
    this.clientRepository = clientRepository;
    this.clientDetailsRepository = clientDetailsRepository;
    this.addressDetailsRepository = addressDetailsRepository;
    this.accountDetailsRepository = accountDetailsRepository;
  }

  @Override
  @Transactional
  public CreateClientResponse createClient(CreateClientRequest request) {
    // Step 1: Create client master record
    Long clientId = clientRepository.createClient(
        request.getClientName(),
        "SYSTEM" // In production, get from security context
    );

    // Step 2: Save client details if provided
    if (request.getClientDetails() != null) {
      ClientDetailsCommand details = request.getClientDetails();
      clientDetailsRepository.saveClientDetails(
          clientId,
          details.getFatherName(),
          details.getMotherName(),
          details.getGender(),
          details.getDateOfBirth(),
          details.getMaritalStatus(),
          details.getSpouseName(),
          details.getNid(),
          "SYSTEM");
    }

    // Step 3: Save addresses if provided
    if (request.getAddresses() != null && !request.getAddresses().isEmpty()) {
      for (AddressCommand address : request.getAddresses()) {
        addressDetailsRepository.saveAddress(
            clientId,
            address.getAddress(),
            address.getAddressTypeId(),
            address.getCountryId(),
            address.getDivisionId(),
            address.getDistrictId(),
            address.getThanaId(),
            address.getCity(),
            address.getZipCode(),
            address.getMobileNo(),
            address.getEmail(),
            "SYSTEM");
      }
    }

    // Step 4: Create accounts if provided
    if (request.getAccounts() != null && !request.getAccounts().isEmpty()) {
      for (AccountCommand account : request.getAccounts()) {
        accountDetailsRepository.createAccount(
            account.getOfficeId(),
            clientId,
            account.getAccountTitle(),
            account.getAccountOpenDate(),
            account.getEffectiveDate(),
            account.getExpiryDate(),
            account.getLimitAmount(),
            account.getEntityId() != null ? account.getEntityId() : "C",
            "SYSTEM");
      }
    }

    return new CreateClientResponse(
        clientId,
        "Client created successfully with ID: " + clientId,
        "SUCCESS");
  }

  @Override
  public GetClientResponse getClientById(Long clientId) {
    GetClientResponse response = new GetClientResponse();
    String clientName = clientRepository.getClientById(clientId);
    response.setClientId(clientId);
    response.setClientName(clientName);

    // Fetch details
    response.setClientDetails(clientDetailsRepository.getClientDetails(clientId));

    // Fetch addresses
    response.setAddresses(addressDetailsRepository.getAddressesByClientId(clientId));

    // Fetch accounts
    response.setAccounts(accountDetailsRepository.getAccountsByClientId(clientId));

    return response;
  }

  @Override
  public List<GetClientResponse> getAllClients() {
    return clientRepository.listClients();
  }

  @Override
  @Transactional
  public CreateClientResponse updateClient(Long clientId, CreateClientRequest request) {
    clientRepository.updateClient(
        clientId,
        request.getClientName(),
        "SYSTEM");

    // Update details, addresses, accounts as needed
    if (request.getClientDetails() != null) {
      ClientDetailsCommand details = request.getClientDetails();
      clientDetailsRepository.saveClientDetails(
          clientId,
          details.getFatherName(),
          details.getMotherName(),
          details.getGender(),
          details.getDateOfBirth(),
          details.getMaritalStatus(),
          details.getSpouseName(),
          details.getNid(),
          "SYSTEM");
    }

    return new CreateClientResponse(
        clientId,
        "Client updated successfully",
        "SUCCESS");
  }

  @Override
  @Transactional
  public void deleteClient(Long clientId) {
    // Delete client (cascade will handle related records)
    clientRepository.deleteClient(clientId);
  }
}

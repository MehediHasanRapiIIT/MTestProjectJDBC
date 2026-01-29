package com.leads.microcube.testproject.controller;

import com.leads.microcube.testproject.command.CreateClientRequest;
import com.leads.microcube.testproject.command.CreateClientResponse;
import com.leads.microcube.testproject.contract.ClientService;
import com.leads.microcube.testproject.query.GetClientResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
// Configure appropriately in production
public class ClientController {

  private final ClientService clientService;

  public ClientController(ClientService clientService) {
    this.clientService = clientService;
  }

  @PostMapping
  public ResponseEntity<CreateClientResponse> createClient(
      @Valid @RequestBody CreateClientRequest request) {
    CreateClientResponse response = clientService.createClient(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{clientId}")
  public ResponseEntity<GetClientResponse> getClient(
      @PathVariable Long clientId) {
    GetClientResponse response = clientService.getClientById(clientId);
    return ResponseEntity.ok(response);
  }

  @GetMapping
  public ResponseEntity<List<GetClientResponse>> getAllClients() {
    List<GetClientResponse> clients = clientService.getAllClients();
    return ResponseEntity.ok(clients);
  }

  @PutMapping("/{clientId}")
  public ResponseEntity<CreateClientResponse> updateClient(
      @PathVariable Long clientId,
      @Valid @RequestBody CreateClientRequest request) {
    CreateClientResponse response = clientService.updateClient(clientId, request);
    return ResponseEntity.ok(response);
  }

  @DeleteMapping("/{clientId}")
  public ResponseEntity<Void> deleteClient(@PathVariable Long clientId) {
    clientService.deleteClient(clientId);
    return ResponseEntity.noContent().build();
  }
}

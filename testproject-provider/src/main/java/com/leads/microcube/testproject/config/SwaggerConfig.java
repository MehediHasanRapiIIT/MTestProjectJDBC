package com.leads.microcube.testproject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

  @Value("${server.port:8081}")
  private String serverPort;

  @Bean
  public OpenAPI clientRegistrationOpenAPI() {
    Server localServer = new Server();
    localServer.setUrl("http://localhost:" + serverPort);
    localServer.setDescription("Local Development Server");

    Contact contact = new Contact();
    contact.setName("LEADS Corporation - Software Services Division");
    contact.setEmail("support@leads.com.bd");
    contact.setUrl("https://www.leads.com.bd");

    License license = new License()
      .name("Internal Use Only")
      .url("https://www.leads.com.bd/license");

    Info info = new Info()
      .title("Client Registration System API")
      .version("1.0.0")
      .description("JDBC-based Client Registration System following Microcube Architecture. " +
        "This API provides endpoints for managing clients, their details, addresses, accounts, " +
        "and reference data for dropdowns.")
      .contact(contact)
      .license(license);

    return new OpenAPI()
      .info(info)
      .servers(List.of(localServer));
  }
}


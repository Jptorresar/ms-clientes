package com.banking.clientes.msclientes.application.port.output.db;

import com.banking.clientes.msclientes.domain.entity.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepositoryPort {

    Client save(Client client);
    Optional<Client> findById(Long id);
    Optional<Client> findByIdentification(String identification);
    List<Client> findAll();
    void deleteById(Long id);
}

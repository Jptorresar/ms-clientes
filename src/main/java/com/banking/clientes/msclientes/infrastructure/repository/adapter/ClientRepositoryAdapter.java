package com.banking.clientes.msclientes.infrastructure.repository.adapter;

import com.banking.clientes.msclientes.application.port.output.db.ClientRepositoryPort;
import com.banking.clientes.msclientes.domain.entity.Client;
import com.banking.clientes.msclientes.infrastructure.repository.entity.ClientEntity;
import com.banking.clientes.msclientes.infrastructure.repository.port.ClientJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClientRepositoryAdapter implements ClientRepositoryPort {

    private final ClientJpaRepository jpa;

    @Override
    public Client save(Client client) {
        ClientEntity saved = jpa.save(toEntity(client));
        return toDomain(saved);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Client> findByIdentification(String identification) {
        ClientEntity entity = jpa.findByIdentification(identification);
        return Optional.ofNullable(entity).map(this::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    // ---------- Mapping ----------
    private ClientEntity toEntity(Client client) {
        if (client == null) return null;
        return ClientEntity.builder()
                .id(client.getId())
                .identification(client.getIdentification())
                .name(client.getName())
                .gender(client.getGender())
                .age(client.getAge())
                .address(client.getAddress())
                .phone(client.getPhone())
                .password(client.getPassword())
                .status(client.getStatus())
                .build();
    }

    private Client toDomain(ClientEntity entity) {
        if (entity == null) return null;
        return Client.builder()
                .id(entity.getId())
                .identification(entity.getIdentification())
                .name(entity.getName())
                .gender(entity.getGender())
                .age(entity.getAge())
                .address(entity.getAddress())
                .phone(entity.getPhone())
                .password(entity.getPassword())
                .status(entity.getStatus())
                .build();
    }
}

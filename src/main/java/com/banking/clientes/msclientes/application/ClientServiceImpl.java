package com.banking.clientes.msclientes.application;

import com.banking.clientes.msclientes.application.dto.ApiResponse;
import com.banking.clientes.msclientes.application.dto.ClientDTO;
import com.banking.clientes.msclientes.application.exception.ClientAlreadyExistsException;
import com.banking.clientes.msclientes.application.exception.ClientNotFoundException;
import com.banking.clientes.msclientes.application.port.interactor.IClientService;
import com.banking.clientes.msclientes.application.port.output.db.ClientRepositoryPort;
import com.banking.clientes.msclientes.domain.entity.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final ClientRepositoryPort repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse<ClientDTO> create(ClientDTO dto) {
        repository.findByIdentification(dto.getIdentification()).ifPresent(c -> {
            throw new ClientAlreadyExistsException(dto.getIdentification());
        });

        dto.setPassword(passwordEncoder.encode(dto.getPassword()));

        Client saved = repository.save(toDomain(dto));
        return new ApiResponse<>("Client successfully created", toDTO(saved));
    }

    @Override
    public ApiResponse<ClientDTO> getByIdentification(Long identification) {
        Client client = repository.findByIdentification(String.valueOf(identification))
                .orElseThrow(() -> new ClientNotFoundException(identification));
        return new ApiResponse<>("Client successfully retrieved", toDTO(client));
    }

    @Override
    public ApiResponse<ClientDTO> getById(Long id) {
        Client client = repository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
        return new ApiResponse<>("Client successfully retrieved", toDTO(client));
    }

    @Override
    public ApiResponse<List<ClientDTO>> list() {
        List<ClientDTO> clients = repository.findAll().stream().map(this::toDTO).toList();
        return new ApiResponse<>("Client list successfully retrieved", clients);
    }

    @Override
    public ApiResponse<ClientDTO> update(Long id, ClientDTO dto) {
        Client existing = repository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        updateFrom(existing, dto);
        Client updated = repository.save(existing);

        return new ApiResponse<>("Client successfully updated", toDTO(updated));
    }

    @Override
    public ApiResponse<ClientDTO> delete(Long id) {
        Client existing = repository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        repository.deleteById(id);
        return new ApiResponse<>("Client successfully deleted", toDTO(existing));
    }

    // ------- mapping --------
    private Client toDomain(ClientDTO dto) {
        if (dto == null) return null;
        return Client.builder()
                .id(dto.getId())
                .name(dto.getName())
                .gender(dto.getGender())
                .age(dto.getAge())
                .identification(dto.getIdentification())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .status(dto.getStatus())
                .build();
    }

    private ClientDTO toDTO(Client client) {
        if (client == null) return null;
        return ClientDTO.builder()
                .id(client.getId())
                .name(client.getName())
                .gender(client.getGender())
                .age(client.getAge())
                .identification(client.getIdentification())
                .address(client.getAddress())
                .phone(client.getPhone())
                .status(client.getStatus())
                .build();
    }

    private void updateFrom(Client existing, ClientDTO dto) {
        existing.setName(dto.getName());
        existing.setGender(dto.getGender());
        existing.setAge(dto.getAge());
        existing.setIdentification(dto.getIdentification());
        existing.setAddress(dto.getAddress());
        existing.setPhone(dto.getPhone());
        existing.setPassword(dto.getPassword());
        existing.setStatus(dto.getStatus());
    }
}

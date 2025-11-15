package com.banking.clientes.msclientes.infrastructure.controller;

import com.banking.clientes.msclientes.application.dto.ApiResponse;
import com.banking.clientes.msclientes.application.dto.ClientDTO;
import com.banking.clientes.msclientes.application.port.interactor.IClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    @Autowired
    private IClientService service;

    @PostMapping
    public ResponseEntity<ApiResponse<ClientDTO>> create(@Valid @RequestBody ClientDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping("/{identification}")
    public ResponseEntity<ApiResponse<ClientDTO>> getByIdentification(@PathVariable String identification) {
        return ResponseEntity.ok(service.getByIdentification(Long.valueOf(identification)));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse<ClientDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClientDTO>>> list() {
        return ResponseEntity.ok(service.list());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientDTO>> update(@PathVariable Long id,
                                                         @Valid @RequestBody ClientDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientDTO>> delete(@PathVariable Long id) {
        return ResponseEntity.ok(service.delete(id));
    }
}

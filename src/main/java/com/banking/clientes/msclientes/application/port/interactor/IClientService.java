package com.banking.clientes.msclientes.application.port.interactor;

import com.banking.clientes.msclientes.application.dto.ApiResponse;
import com.banking.clientes.msclientes.application.dto.ClientDTO;

import java.util.List;

public interface IClientService {
    ApiResponse<ClientDTO> create(ClientDTO dto);
    ApiResponse<ClientDTO> getByIdentification(Long identification);
    ApiResponse<ClientDTO> getById(Long id);
    ApiResponse<List<ClientDTO>> list();
    ApiResponse<ClientDTO> update(Long id, ClientDTO dto);
    ApiResponse<ClientDTO> delete(Long id);

}

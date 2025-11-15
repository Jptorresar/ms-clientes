package com.banking.clientes.msclientes.application.exception;

import org.springframework.http.HttpStatus;

public class ClientNotFoundException extends ApplicationException {

    public ClientNotFoundException(Long identification) {
        super("Client with identification " + identification + " already exists",
                "CLIENT_ALREADY_EXISTS",
                HttpStatus.CONFLICT);
    }
}

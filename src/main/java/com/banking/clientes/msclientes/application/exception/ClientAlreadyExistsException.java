package com.banking.clientes.msclientes.application.exception;

import org.springframework.http.HttpStatus;

public class ClientAlreadyExistsException extends ApplicationException {

    public ClientAlreadyExistsException(String identification) {
        super("Client with identification " + identification + " already exists",
                "CLIENT_ALREADY_EXISTS",
                HttpStatus.CONFLICT);
    }
}

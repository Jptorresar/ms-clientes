package com.banking.clientes.msclientes.domain.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Client extends Person {
    private Long id;
    private String password;
    private Boolean status;
}


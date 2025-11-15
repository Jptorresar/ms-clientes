package com.banking.clientes.msclientes.application.dto;

import lombok.*;
@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class ClientDTO {
    private Long id;
    private String identification;
    private String name;
    private String gender;
    private int age;
    private String address;
    private String phone;
    private String password;
    private Boolean status;
}

package com.banking.clientes.msclientes.domain.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Person {
    private String identification;
    private String name;
    private String gender;
    private int age;
    private String address;
    private String phone;
}

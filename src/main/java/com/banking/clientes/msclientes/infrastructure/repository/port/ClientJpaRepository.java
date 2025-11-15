package com.banking.clientes.msclientes.infrastructure.repository.port;

import com.banking.clientes.msclientes.infrastructure.repository.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientJpaRepository extends JpaRepository<ClientEntity, Long> {
    ClientEntity findByIdentification(String identification);
}

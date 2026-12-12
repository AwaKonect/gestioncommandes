package com.gestion.gestioncommandes.repository;

import com.gestion.gestioncommandes.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository
        extends JpaRepository<Client, Long> {
}

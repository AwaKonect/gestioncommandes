package com.gestion.gestioncommandes.repository;

import com.gestion.gestioncommandes.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}
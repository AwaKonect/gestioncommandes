package com.gestion.gestioncommandes.repository;

import com.gestion.gestioncommandes.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDetailRepository
        extends JpaRepository<OrderDetail, Long> {
}

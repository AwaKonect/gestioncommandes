package com.gestion.gestioncommandes.repository;

import com.gestion.gestioncommandes.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}

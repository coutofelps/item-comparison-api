package com.mercadolivre.comparison.repository;

import com.mercadolivre.comparison.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

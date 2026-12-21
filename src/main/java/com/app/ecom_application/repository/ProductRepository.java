package com.app.ecom_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.ecom_application.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

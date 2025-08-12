package com.spring_start.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_start.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

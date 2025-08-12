package com.app.repository;

import org.springframework.data.repository.CrudRepository;

import com.app.entity.Product;

public interface ProductRepository extends CrudRepository<Product, Integer> {

}

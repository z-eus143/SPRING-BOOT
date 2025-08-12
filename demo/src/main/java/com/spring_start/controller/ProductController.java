package com.spring_start.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring_start.model.Product;
import com.spring_start.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductRepository productRepo;

	@GetMapping("/fetch")
	public List<Product> getAll() {
		return productRepo.findAll();
	}

	@PostMapping("/save")
	public Product save(@RequestBody Product product) {
		return productRepo.save(product);
	}

}

package com.satyam.service;

import org.springframework.stereotype.Service;

import com.satyam.entity.Product;
import com.satyam.repo.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;

	public Product getProduct(String id) {
		
		return productRepository.findById(id).orElse(null);
	}
	
	
	
	
	
}

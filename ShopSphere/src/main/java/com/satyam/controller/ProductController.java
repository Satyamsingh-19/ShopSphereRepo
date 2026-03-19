package com.satyam.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.entity.Product;
import com.satyam.service.ProductService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/product/api")
public class ProductController {
	
	private final ProductService productService;
	
	@GetMapping("/getProduct/{id}")
	public Product postMethodName(@PathVariable String id) {
		
		
		return productService.getProduct(id) ;
	}
	

}

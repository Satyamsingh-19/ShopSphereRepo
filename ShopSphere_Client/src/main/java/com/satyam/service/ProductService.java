package com.satyam.service;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.satyam.dto.ProductDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	String URL="http://localhost:1998/product/api/";
	RestTemplate restTemplate=new RestTemplate();
	
	
	public ProductDto getProduct(String productId) {
		
		String API="getProduct/"+productId;
		
		return restTemplate.getForObject(URL+API, ProductDto.class);
		
	}

}

package com.satyam.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.satyam.entity.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

}

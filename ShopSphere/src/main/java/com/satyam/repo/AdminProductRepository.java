package com.satyam.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.satyam.entity.Product;

@Repository
public interface AdminProductRepository extends MongoRepository<Product, String> {

	 Optional<Product> findByName(String name);
	 List<Product> findAllByName(String name);

}

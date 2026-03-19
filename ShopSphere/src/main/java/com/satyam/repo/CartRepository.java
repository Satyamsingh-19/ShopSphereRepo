package com.satyam.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.satyam.dto.CartDto;
import com.satyam.entity.Cart;

public interface CartRepository extends MongoRepository<Cart, String> {

	

	Cart findByUserEmailAndProductId(String userEmail, String productId);

	List<CartDto> findAllByUserEmail(String userEmail);

}

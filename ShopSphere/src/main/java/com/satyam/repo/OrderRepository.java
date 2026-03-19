package com.satyam.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.satyam.entity.Order;
import com.satyam.entity.Product;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {

	List<Order> findAllByUserEmail(String userEmail);
}

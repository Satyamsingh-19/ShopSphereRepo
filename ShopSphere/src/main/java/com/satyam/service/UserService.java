package com.satyam.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.satyam.dto.LoginDTO;
import com.satyam.dto.OrderDto;
import com.satyam.entity.Order;
import com.satyam.entity.Product;
import com.satyam.entity.User;
import com.satyam.repo.AuthRepository;
import com.satyam.repo.OrderRepository;
import com.satyam.repo.UserProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private  final UserProductRepository userProductRepository;
	private final OrderRepository orderRepository;
	private final AuthRepository authRepository;
	public List<Product> getAllProduct() {
		
		return userProductRepository.findAll();
	}
	public List<Order> getAllOrder(OrderDto orderDto) {
		
		List<Order> order= orderRepository.findAllByUserEmail(orderDto.getUserEmail());
		
		return order;
	}
	public LoginDTO getUser(String userEmail) {
		
		User user=authRepository.findById(userEmail).orElse(null);
		LoginDTO loginDTO =LoginDTO.builder()
				.name(user.getName())
				.email(userEmail)
				.role(user.getRole())
				.build();
		
		return loginDTO ;
	}

	
	
}

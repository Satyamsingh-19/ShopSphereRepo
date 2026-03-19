package com.satyam.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.satyam.controller.OrderController;
import com.satyam.dto.OrderDto;
import com.satyam.entity.Order;
import com.satyam.entity.Product;
import com.satyam.repo.OrderRepository;
import com.satyam.repo.UserProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

  
	private final UserProductRepository userproductRepository;
	private final OrderRepository orderRepository;

   
	public boolean createOrder(OrderDto orderDto) {
		
		Product product=userproductRepository.findById(orderDto.getProductId()).orElse(null);
		System.out.println(orderDto.getUserEmail());
		if(product!=null) {
		Order order=Order.builder()
				.productId(orderDto.getProductId())
				.userEmail(orderDto.getUserEmail())
				.totalPrice(orderDto.getQuantity()*product.getPrice())
				.quantity(orderDto.getQuantity())
				.status("On the Way")
				.orderDateTime(LocalDateTime.now())
				.build();
		orderRepository.save(order);
		
		product.setStock(product.getStock()-orderDto.getQuantity());
		userproductRepository.save(product);
		return true;
		
		}else {
			
			return false;
		}
		
		
	}

}


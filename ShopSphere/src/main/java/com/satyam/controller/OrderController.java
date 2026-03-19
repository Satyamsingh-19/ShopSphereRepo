package com.satyam.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.dto.OrderDto;
import com.satyam.service.OrderService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/order/api")
public class OrderController {

	private final OrderService orderService;
	
	@PostMapping("/order")
	public boolean createOrder(@RequestBody OrderDto orderDto) {
		
		
		return orderService.createOrder(orderDto)  ;
	}
	
}

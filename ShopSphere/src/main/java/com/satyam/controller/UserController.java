package com.satyam.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.dto.LoginDTO;
import com.satyam.dto.OrderDto;
import com.satyam.entity.Order;
import com.satyam.entity.Product;
import com.satyam.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
@RequiredArgsConstructor
@RequestMapping("/user/api")
public class UserController {
private final UserService userService;
	
	@GetMapping("/getAllProduct")
	public List<Product> getMethodName() {
		return userService.getAllProduct();
	}
	
	@PostMapping("/getAllOrder")
	public List<Order> getAllOrders(@RequestBody OrderDto orderDto) {
		
		
		return userService.getAllOrder(orderDto);
	}
	
	@GetMapping("/getUser/{userEmail}")
	public LoginDTO getMethodName(@PathVariable String userEmail) {
		return userService.getUser(userEmail);
	}
	
	
	
	
	
}

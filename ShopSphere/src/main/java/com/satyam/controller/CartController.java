package com.satyam.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.dto.CartDto;
import com.satyam.service.CartService;

import lombok.RequiredArgsConstructor;



@RestController
@RequiredArgsConstructor
@RequestMapping("/cart/api")
public class CartController {

	private final CartService cartService;
	
	@PostMapping("/addToCart")
	public boolean addToCart(@RequestBody CartDto cartDto) {
	
		return cartService.addToCart(cartDto);
	}
	
	@GetMapping("/getCart/{userEmail}")
	public List<CartDto> getMethodName(@PathVariable String userEmail) {
		return cartService.getCart(userEmail) ;
	}
	
	@DeleteMapping("/removeFromCart/{userEmail}/{productId}")
	public boolean removeFromCart(@PathVariable String userEmail,
	                           @PathVariable String productId) {
		
		System.out.println(userEmail+productId);

	    return cartService.removeFromCart(userEmail, productId);
	}

}

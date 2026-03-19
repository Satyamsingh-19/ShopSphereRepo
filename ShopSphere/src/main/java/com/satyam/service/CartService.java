package com.satyam.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.satyam.dto.CartDto;
import com.satyam.entity.Cart;
import com.satyam.entity.Product;
import com.satyam.entity.User;
import com.satyam.repo.AuthRepository;
import com.satyam.repo.CartRepository;
import com.satyam.repo.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
	private final CartRepository cartRepository;
	private final ProductRepository  productRepository;
	
	public boolean addToCart(CartDto cartDto) {
	
		Product product=productRepository.findById(cartDto.getProductId()).orElse(null);
		
		if(product==null) return false;
		if(product.getStock()<cartDto.getQuantity())return false;
		
		Cart existCart=cartRepository.findByUserEmailAndProductId(cartDto.getUserEmail(),cartDto.getProductId());
		
		if(existCart==null) {
			
			Cart cart=Cart.builder()
					.userEmail(cartDto.getUserEmail())
					.productId(cartDto.getProductId())
					.quantity(cartDto.getQuantity())
					.addTime(LocalDateTime.now())
					.build();
			
			cartRepository.save(cart);
		}else {
			return false;
		}
		
		return true;
		
	}

	public List<CartDto> getCart(String userEmail) {
		
		return cartRepository.findAllByUserEmail(userEmail);
		
	}

	public boolean removeFromCart(String userEmail, String productId) {
		
		Cart cart=cartRepository.findByUserEmailAndProductId(userEmail, productId);
		if(cart!=null) {
		cartRepository.delete(cart);
		return true;
		}
		return false;
	}

}

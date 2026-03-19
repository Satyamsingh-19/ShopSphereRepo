package com.satyam.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "orders")
public class Order {
	
	@Id
	private String id;
	private String userEmail;
	private String productId;
	private double totalPrice;
	private int quantity;
	private String status;
	private LocalDateTime orderDateTime;

}

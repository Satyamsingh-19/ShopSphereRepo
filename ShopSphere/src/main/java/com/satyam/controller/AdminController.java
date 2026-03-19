package com.satyam.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.satyam.dto.AddProductDTO;
import com.satyam.entity.Product;
import com.satyam.service.AdminService;

import lombok.RequiredArgsConstructor;




@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/api")
public class AdminController {

	private final AdminService adminService;
	@PostMapping("/saveProduct")
	public Boolean saveProduct(@ModelAttribute AddProductDTO addProductDTO, @RequestPart MultipartFile img) {
		
		try {
			return adminService.saveProduct(addProductDTO, img);
		}catch (Exception e) {
			return false;
		}
		
	}
	
	@GetMapping("/getAllProduct")
	public List<Product> getMethodName() {
		return adminService.getAllProduct();
	}
	
	
	
	
}

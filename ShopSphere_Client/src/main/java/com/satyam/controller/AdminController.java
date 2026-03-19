package com.satyam.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.satyam.dto.AddProductDTO;
import com.satyam.service.AdminService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {
	private final AdminService adminService;
	
	@GetMapping("/add-product")
	public String addProduct() {
		return "uploadProduct";
	}
	
	@PostMapping("/add-product")
	public String addProduct(@ModelAttribute AddProductDTO addRequest, @RequestPart MultipartFile img , Model m) throws IOException {
		
		 boolean result=adminService.saveProduct(addRequest, img);
		
		if(result) {
			m.addAttribute("msg", "Product Add SuccessFully!");
			return "uploadProduct";
			}else { 
				m.addAttribute("msg", "Product Already Exist!");
				return "uploadProduct";
				}
	}
	
	@GetMapping("/view-products")
	public String viewProducts(Model m) {
		
		m.addAttribute("products", adminService.getAllProduct()) ;
		
		return "viewProduct";
	}
	
	
}

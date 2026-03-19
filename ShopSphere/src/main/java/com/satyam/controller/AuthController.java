package com.satyam.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.dto.LoginDTO;
import com.satyam.dto.RegisterDTO;
import com.satyam.service.AuthService;

import lombok.RequiredArgsConstructor;



@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
private final AuthService authService;
	
	@PostMapping("/login")
	public LoginDTO login(@RequestBody LoginDTO request) {
		
		return authService.checkUser(request);
	}
	
	@PostMapping("/register")
	public boolean register(@RequestBody RegisterDTO request) {
	
		System.out.println("RestController Client :: "+ request.getEmail());
		return authService.saveUser(request) ;
	}
	
	@GetMapping("/forgetPassword")
	public String forgetPassword() {
		return new String();
	}
	
	@GetMapping("/changePassword")
	public String changePassword() {
		return new String();
	}
	
	
	
	
}

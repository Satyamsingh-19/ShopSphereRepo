package com.satyam.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.satyam.dto.LoginDTO;
import com.satyam.dto.RegisterDTO;
import com.satyam.entity.User;
import com.satyam.repo.AuthRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
private final AuthRepository authRepository;


	public boolean saveUser(RegisterDTO request) {
		System.out.println(request.getEmail());
		User user=authRepository.findById(request.getEmail()).orElse(null);
		
		if(user==null) {
			User u= User.builder()
					.email(request.getEmail())
					.name(request.getName())
					.phone(request.getPhone())
					.age(request.getAge())
					.address(request.getAddress())
					.password(request.getPassword())
					.role("USER")
					.creationTime(LocalDateTime.now()).build();
			authRepository.save(u);
			return true;
		}else
		return false;
		
	}


	public LoginDTO checkUser(LoginDTO request) {
		User user=authRepository.findById(request.getEmail()).orElse(null);
		
		if(user!=null) {
			if(user.getPassword().equals(request.getPassword())) {
				
				request.setName(user.getName());
				request.setRole(user.getRole());
				return request;
			}
		}
		return request;
	}

}

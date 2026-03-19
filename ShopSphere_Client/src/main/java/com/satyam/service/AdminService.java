package com.satyam.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.satyam.dto.AddProductDTO;
import com.satyam.dto.ProductDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {
	
	String URL="http://localhost:1998/admin/api/";
	RestTemplate restTemplate=new RestTemplate();
	
	public boolean saveProduct(AddProductDTO addRequest, MultipartFile img) throws IOException {
		
		String API="saveProduct";
	HttpHeaders headers=new HttpHeaders();
	headers.setContentType(MediaType.MULTIPART_FORM_DATA);
	
	MultiValueMap<String, Object> body=new LinkedMultiValueMap<>();
	
	body.add("name", addRequest.getName());
	body.add("description",addRequest.getDescription());
	body.add("price", addRequest.getPrice());
	body.add("stoke", addRequest.getStock());
	 
	body.add("img", new ByteArrayResource(img.getBytes()) {
		
		@Override
		public String getFilename() {
			return img.getOriginalFilename();
		}
	});
	
	HttpEntity<MultiValueMap<String, Object>> requestEntity=new HttpEntity<MultiValueMap<String,Object>>(body,headers);
	ResponseEntity<Boolean> response=restTemplate.postForEntity(URL+API, requestEntity, Boolean.class);
		return response.getBody();
	}

	public List<ProductDto> getAllProduct() {
		String API="getAllProduct";
		
		ResponseEntity<List<ProductDto>> res=restTemplate.exchange(URL+API, HttpMethod.GET,null,new ParameterizedTypeReference<List<ProductDto>>() {});
		
		return res.getBody();
	}

}
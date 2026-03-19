package com.satyam.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.satyam.dto.AddProductDTO;
import com.satyam.entity.Product;
import com.satyam.repo.AdminProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {
	private final AdminProductRepository adminProductRepository;
	
	public Boolean saveProduct(AddProductDTO addProductDTO, MultipartFile img) throws IOException {

	    Product product = adminProductRepository
	            .findByName(addProductDTO.getName())
	            .orElse(null);

	    if(product == null) {

	        String uploadDir = "src/main/resources/static/images/products/";
	        String fileName = img.getOriginalFilename();

	        Path path = Paths.get(uploadDir, fileName);
	        Files.write(path, img.getBytes());

	        Product p = new Product();
	        p.setName(addProductDTO.getName());
	        p.setPrice(addProductDTO.getPrice());
	        p.setDescription(addProductDTO.getDescription());
	        p.setStock(addProductDTO.getStock());
	        p.setImageUrl("http://localhost:1998/images/products/" + fileName);

	        adminProductRepository.save(p);

	        return true;
	    }

	    return false;
	}

	public List<Product> getAllProduct() {
		
		return adminProductRepository.findAll();
	}

}

package com.internship.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.internship.model.Product;
import com.internship.repository.ProductRepo;

@Service
public class AdminService {
	
	@Autowired
	private ProductRepo productRepo;
	
	public Product addProduct(Product product,MultipartFile image) throws IOException {
		product.setImageName(image.getOriginalFilename());
		product.setImageType(image.getContentType());
		product.setImageData(image.getBytes());
		return productRepo.save(product);
	}

	public Product updateProduct(long id, Product product, MultipartFile imageFile) throws IOException {
		Product existing=productRepo.findById(id)
				.orElseThrow(()->new RuntimeException("product not found"));
		if(imageFile!=null && !imageFile.isEmpty()) {
			existing.setImageName(imageFile.getOriginalFilename());
			existing.setImageType(imageFile.getContentType());
			existing.setImageData(imageFile.getBytes());
		}
		return productRepo.save(product);
	}

	public Product getProductById(long id) {
		return productRepo.findById(id).orElse(null);
	}

	public void deleteProduct(long id) {
		productRepo.deleteById(id);
		
	}

}

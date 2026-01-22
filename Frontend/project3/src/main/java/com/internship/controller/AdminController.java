package com.internship.controller;


import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.internship.model.Product;
import com.internship.service.AdminService;

//@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/admin/products")
@CrossOrigin
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	@GetMapping("/test")
	public String test() {
	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    System.out.println(auth.getAuthorities());
	    return "OK";
	}
	
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Product> addProduct(@RequestPart("product") Product product,@RequestPart(value = "imageFile",required = false) MultipartFile imageFile){
		System.out.println("PRODUCT: " + product.getName());
		System.out.println("IMAGE: " + (imageFile != null));

		try {
			 return ResponseEntity.ok(adminService.addProduct(product,imageFile));
					 
		} catch (Exception e) {
			return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
		} 
	}
	
	@PutMapping(value = "/{id}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Product> updateProduct(@PathVariable long id,@RequestPart("product") Product product,@RequestPart("imageFile") MultipartFile imageFile){
		try {
			return ResponseEntity.ok(adminService.updateProduct(id,product,imageFile));
		} catch (IOException e) {
			return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
		}
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable long id){
		Product product=adminService.getProductById(id);
		if(product!=null) {
			return ResponseEntity.ok(product);
		}
		else {
			return new ResponseEntity<>(new Product(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String,String>> deleteOne(@PathVariable long id){
		Product product=adminService.getProductById(id);
		if(product!=null) {
			adminService.deleteProduct(id);
			return ResponseEntity.ok(Map.of("message","product deleted successfully"));
		}
		else {
			return new ResponseEntity<>(Map.of("message","product not found"),HttpStatus.BAD_REQUEST);
		}
	}
}

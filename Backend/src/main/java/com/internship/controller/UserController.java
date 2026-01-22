package com.internship.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.internship.model.Product;
import com.internship.model.User;
import com.internship.service.UserService;

import jakarta.validation.Valid;

@CrossOrigin
@RestController
@RequestMapping("/product")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable long id){
		return ResponseEntity.ok(userService.getProduct(id));
	}
	@GetMapping()
	public ResponseEntity<List<Product>> getAllProducts(){
		return ResponseEntity.ok(userService.getAllProducts());
	}
	@GetMapping("/search")
	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
		List<Product> products=userService.searchProduct(keyword);
		System.out.println("searching with keyword" +keyword);
		return ResponseEntity.ok(products);
	}
	
	
	
	@PreAuthorize("hasRole('USER')")
	@PostMapping("/order")
	public ResponseEntity<?> placeOrder(){
		return ResponseEntity.ok(userService.placeOrder());
	}
	
	@PreAuthorize("hasRole('USER')")
	@GetMapping("/orders")
	public ResponseEntity<?> getOrders(){
		return ResponseEntity.ok(userService.getOrders());
	}
	
	@PreAuthorize("hasRole('USER')")
	@GetMapping("/profile")
	public ResponseEntity<User> getProfile(){
		return ResponseEntity.ok(userService.getProfile());
	}
	
	
	

}

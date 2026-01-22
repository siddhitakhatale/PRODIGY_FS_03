package com.internship.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;


import com.internship.repository.CartItemRepo;
import com.internship.service.CartService;

@RestController
@RequestMapping("user/cart")
@CrossOrigin
@PreAuthorize("hasRole('USER')")
public class CartController {
	
	@Autowired
	private CartService cartService;
	
	
	
	@PostMapping("/add")
	public ResponseEntity<?> addCart(
			@RequestParam long id,
			@RequestParam int quantity){
		cartService.addToCart(id,quantity);
		return ResponseEntity.ok("Added to cart");
	}
	
	
	@GetMapping
	public ResponseEntity<?> viewCart(){
		return ResponseEntity.ok(cartService.getCart());
	}
	
	@PutMapping("/update")
	public ResponseEntity<?> updateQuantity(@RequestParam long productid,@RequestParam int quantity){
		cartService.updateQuantity(productid,quantity);
		return ResponseEntity.ok("cart updated");
	}
	@DeleteMapping("/clear")
	public ResponseEntity<?> clearCart( ){
		cartService.clearCart();
		return ResponseEntity.ok("cart deleted");
	}
	@DeleteMapping("/remove")
	public ResponseEntity<?> removeItem(@RequestParam long productid){
		cartService.removeFromCart(productid);
		return ResponseEntity.ok("item removed");
		
	}
}

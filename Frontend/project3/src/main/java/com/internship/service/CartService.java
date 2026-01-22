package com.internship.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.internship.model.Cart;
import com.internship.model.CartItem;
import com.internship.model.Product;
import com.internship.model.User;
import com.internship.repository.CartItemRepo;
import com.internship.repository.CartRepo;
import com.internship.repository.ProductRepo;
import com.internship.repository.UserRepo;

import jakarta.transaction.Transactional;

@Service
public class CartService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private CartItemRepo cartItemRepo;
	
	@Autowired
	private CartRepo cartRepo;
	
	private User getCurrentUser() {
		String username=SecurityContextHolder.getContext().getAuthentication().getName();
		return userRepo.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("user not found"));
	}
	@Transactional
	public void removeFromCart(long productId) {
		User user=getCurrentUser();
		Cart cart=user.getCart();
		Product product=productRepo.findById(productId)
				.orElseThrow(() -> new RuntimeException("product not found"));
		
		cartItemRepo.deleteByCartAndProduct(cart,product);
		
	}
	public void addToCart(long id, int quantity) {
		User user=getCurrentUser();
		Product product=productRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("product not found"));
		
		Cart cart=user.getCart();
		if(cart==null) {
			cart=new Cart();
			cart.setUser(user);
			cart=cartRepo.save(cart);
			user.setCart(cart);
		}
		cart.addItem(product, quantity);
		cartRepo.save(cart);
		
	}

	public void updateQuantity(long productId, int quantity) {
		if(quantity<=0) {
			removeFromCart(productId);
			return;
		}
		User user=getCurrentUser();
		Cart cart=user.getCart();
		Product product=productRepo.findById(productId)
				.orElseThrow(()-> new RuntimeException("product not found"));
		
		CartItem cartItem=cartItemRepo
				.findByCartAndProduct(cart,product);
		cartItem.setQuantity(quantity);
		cartItemRepo.save(cartItem);
		
	}
	public Cart getCart() {
		User user=getCurrentUser();
		return user.getCart();
	}
	
    @Transactional
	public void clearCart() {
		User user=getCurrentUser();
		Cart cart=user.getCart();
		if(cart!=null) {
			cartItemRepo.deleteByCart(cart);
		}
		
		
	}

}

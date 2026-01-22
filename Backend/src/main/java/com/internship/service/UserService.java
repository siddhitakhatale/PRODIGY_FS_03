package com.internship.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.internship.model.Cart;
import com.internship.model.Order;
import com.internship.model.Product;
import com.internship.model.User;
import com.internship.repository.CartRepo;
import com.internship.repository.OrderRepo;
import com.internship.repository.ProductRepo;
import com.internship.repository.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private CartRepo cartRepo;
	
	@Autowired
	private OrderRepo orderRepo;
	


	public Product getProduct(long id) {
		return productRepo.findById(id).orElseThrow(()-> new RuntimeException("product not found"));
	}

	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	public List<Product> searchProduct(String keyword) {
		return productRepo.searchProducts(keyword);
	}
    private User getLoggedInUser() {
    	String username=SecurityContextHolder.getContext()
    			.getAuthentication()
    			.getName();
    	return userRepo.findByUsername(username).orElseThrow(
    			() -> new RuntimeException("user not found")
    			);
    }
	
	public List<Order> getOrders() {
		User user=getLoggedInUser();
		return orderRepo.findByUser(user);
	}

	public Order placeOrder() {
		User user=getLoggedInUser();
		Cart cart=user.getCart();
		if(cart==null || cart.getItems().isEmpty()) {
			throw new RuntimeException("cart is empty");
		}
		Order order=new Order();
		order.setUser(user);
		order.setOrderDate(LocalDateTime.now());
		order.setStatus("PLACED");
		
		cart.getItems().forEach(item -> {
			order.addItem(item.getProduct(), item.getQuantity());
		});
		cart.clear();
		cartRepo.save(cart);
		return orderRepo.save(order);
	}
	

	public User getProfile() {
		return getLoggedInUser();
	}

	

}

package com.internship.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.internship.config.JwtUtil;
import com.internship.model.Cart;
import com.internship.model.LoginResponse;
import com.internship.model.User;
import com.internship.repository.CartRepo;
import com.internship.repository.UserRepo;

@Service
public class AuthService {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private CartRepo cartRepo;
	
	@Autowired 
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtil jwtUtil;
	public LoginResponse login(String username, String password) {
		Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
		);
		String role=authentication.getAuthorities()
				.iterator()
				.next()
				.getAuthority()
				.replace("ROLE_","");
		String token=jwtUtil.generateToken(username, "ROLE_"+role);
		
		return new LoginResponse(token, role);
	}
	public User register(User user) {
		if(userRepo.existsByUsername(user.getUsername())){
			throw new RuntimeException("username aldready exists");
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("ROLE_USER");
		
		User savedUser=userRepo.save(user);
		Cart cart=new Cart();
		cart.setUser(savedUser);
		cartRepo.save(cart);
		return userRepo.save(savedUser);
	}
}

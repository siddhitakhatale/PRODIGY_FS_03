package com.internship.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.internship.model.DTO;
import com.internship.model.LoginResponse;
import com.internship.model.User;
import com.internship.service.AuthService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody DTO loginRequest){
		try {
			return ResponseEntity.ok(authService.login(loginRequest.getUsername(),loginRequest.getPassword()));
		}
		catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
		}
		
	}
	@PostMapping("/register")
	public ResponseEntity<User> register(@Valid @RequestBody User user){
		return ResponseEntity.ok(authService.register(user));
	}
}

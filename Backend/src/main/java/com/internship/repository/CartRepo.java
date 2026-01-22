package com.internship.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.internship.model.Cart;
import com.internship.model.User;

public interface CartRepo extends JpaRepository<Cart, Long> {
	Optional<Cart> findByUser(User user);
}

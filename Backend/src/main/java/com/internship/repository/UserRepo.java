package com.internship.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.internship.model.Admin;
import com.internship.model.User;

public interface UserRepo extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);

	boolean existsByUsername(String username);
	
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);


}

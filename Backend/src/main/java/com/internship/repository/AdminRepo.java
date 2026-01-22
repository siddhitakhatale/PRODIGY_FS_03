package com.internship.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.internship.model.Admin;

public interface AdminRepo extends JpaRepository<Admin,Long>{

	Optional<Admin> findByUsername(String username);

}

package com.internship.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.internship.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long>{
	 @Query("SELECT p FROM Product p WHERE " +
	           "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	           "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	           "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Product> searchProducts(String keyword);

	

}

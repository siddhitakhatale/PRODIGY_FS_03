package com.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.internship.model.Order;
import com.internship.model.User;

public interface OrderRepo extends JpaRepository<Order, Long>{

	

	List<Order> findByUser(User user);


}

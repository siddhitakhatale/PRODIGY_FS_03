package com.internship.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.internship.model.Cart;
import com.internship.model.CartItem;
import com.internship.model.Product;
import com.internship.model.User;

public interface CartItemRepo extends JpaRepository<CartItem, Long>{
	@Modifying
	@Query("DELETE FROM CartItem ci WHERE ci.cart.id = :cartId AND ci.product.id = :productId")
	void deleteByCartAndProduct(Cart cart, Product product);
	CartItem findByCartAndProduct(Cart cart, Product product);
	@Modifying
	@Query("DELETE FROM CartItem ci WHERE ci.cart = :cart")
	void deleteByCart(@Param("cart") Cart cart);

}

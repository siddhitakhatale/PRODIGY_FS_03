package com.internship.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class User {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private long userid;
	
	@NotBlank
	private String username;
	
	@Column(unique = true)
	@NotBlank
	@Email
	private String email;
	
	@Column(unique = true)
	private String phone;
	
	
	private String password;
	
	@NotBlank
	private String address;
	
	private String pincode;
	
	
	
	private String role="ROLE_USER";
	
	@OneToOne(mappedBy ="user",cascade = CascadeType.ALL)
	@JsonIgnore
	private Cart cart;
	
	@OneToMany(mappedBy = "user")
	@JsonIgnore
	private List<Order> orders;
	
	public User() {
		
	}

	

	public User(long userid, @NotBlank String username, @NotBlank @Email String email, String phone,
			@NotBlank String password, @NotBlank String address, String pincode, String role, Cart cart,
			List<Order> orders) {
		this.userid = userid;
		this.username = username;
		this.email = email;
		this.phone = phone;
		this.password = password;
		this.address = address;
		this.pincode = pincode;
		this.role = role;
		this.cart = cart;
		this.orders = orders;
	}


	public long getUserid() {
		return userid;
	}



	public void setUserid(long userid) {
		this.userid = userid;
	}



	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	

	public Cart getCart() {
		return cart;
	}

	public void setCart(Cart cart) {
		this.cart = cart;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	

	
	

}

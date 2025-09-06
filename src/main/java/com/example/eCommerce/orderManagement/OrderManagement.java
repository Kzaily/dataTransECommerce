package com.example.eCommerce.orderManagement;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagement;
import com.example.eCommerce.productManagement.ProductManagement;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

@Entity
public class OrderManagement {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	  @ManyToMany
	    @JoinTable(
	        name = "order_products",
	        joinColumns = @JoinColumn(name = "order_id"),
	        inverseJoinColumns = @JoinColumn(name = "product_id")
	    )
	private Set<ProductManagement> products;
	@NotNull
	@Column(precision = 14, scale = 2)
	private BigDecimal price;
	
	@Column(precision = 14, scale = 2)
	private BigDecimal discount;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private UserManagement user;
	@NotNull
	@PastOrPresent
	private LocalDateTime orderDateTime;
	@NotNull
	@Enumerated(EnumType.STRING)
	private eCommerceStatus status;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public BigDecimal getDiscount() {
		return discount;
	}
	public void setDiscount(BigDecimal discount) {
		this.discount = discount;
	}
	public UserManagement getUser() {
		return user;
	}
	public void setUser(UserManagement user) {
		this.user = user;
	}
	public LocalDateTime getOrderDateTime() {
		return orderDateTime;
	}
	public void setOrderDateTime(LocalDateTime orderDateTime) {
		this.orderDateTime = orderDateTime;
	}
	public eCommerceStatus getStatus() {
		return status;
	}
	public void setStatus(eCommerceStatus status) {
		this.status = status;
	}
	public Set<ProductManagement> getProducts() {
		return products;
	}
	public void setProducts(Set<ProductManagement> products) {
		this.products = products;
	}
	
	
}

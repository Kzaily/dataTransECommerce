package com.example.eCommerce.productManagement;

import java.math.BigDecimal;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagement;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class ProductManagement {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@NotNull
	private String name;
	@NotNull
	private BigDecimal price;
	@NotNull
	private Category category;
	@NotNull
	private Unit unit;
	

	@ManyToOne
	@JoinColumn(name = "merchant_id")
	private UserManagement merchant;
	
	@NotNull
	@Enumerated(EnumType.STRING)
	private eCommerceStatus status;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}


	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public Unit getUnit() {
		return unit;
	}

	public void setUnit(Unit unit) {
		this.unit = unit;
	}


	public UserManagement getMerchant() {
		return merchant;
	}

	public void setMerchant(UserManagement merchant) {
		this.merchant = merchant;
	}

	public eCommerceStatus getStatus() {
		return status;
	}

	public void setStatus(eCommerceStatus status) {
		this.status = status;
	}
	
	

}

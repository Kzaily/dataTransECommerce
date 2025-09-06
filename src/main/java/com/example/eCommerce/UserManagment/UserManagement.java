package com.example.eCommerce.UserManagment;

import com.example.eCommerce.eCommerceStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
@Entity
public class UserManagement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@NotNull
	private String username;
	@NotNull
	private String password;
	@NotNull
	@Enumerated(EnumType.STRING)
	private UserType userType;
	@NotNull
	private String mobile;
	@NotNull
	@Enumerated(EnumType.STRING)
	private eCommerceStatus status;
	
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public UserType getUserType() {
		return userType;
	}
	public void setUserType(UserType userType) {
		this.userType = userType;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public eCommerceStatus getStatus() {
		return status;
	}
	public void setStatus(eCommerceStatus status) {
		this.status = status;
	}
	
	
	
	
	
}

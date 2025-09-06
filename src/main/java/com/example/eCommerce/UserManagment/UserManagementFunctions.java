package com.example.eCommerce.UserManagment;

import java.security.InvalidParameterException;
import java.text.MessageFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.Utils.GeneralFunctions;

@Service
public class UserManagementFunctions {
	@Autowired
	private UserManagementRepository userManagmentRepository;
	@Autowired
	private GeneralFunctions generalFunctions;

	public String hashedPassword(String rawPassword) {
		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

		String hashedPassword = passwordEncoder.encode(rawPassword);

		System.out.println("Hashed password: " + hashedPassword);
		return hashedPassword;
	}

	public Boolean passwordVerfication(String enteredPassword, String hashedPassword) {
		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

		if (passwordEncoder.matches(enteredPassword, hashedPassword)) {
			System.out.println("Password matches!");
			return true;
		} else {
			System.out.println("Invalid password.");
			return false;
		}
	}

	public Boolean userAuthentication() {
		return true;
	}

	public Boolean mobileValidation(String mobile) {
		String regex = "^(77|78|73|71)\\d{7}$";

		if (mobile.matches(regex))
			return true;

		return false;
	}

	public boolean isValidUserType(String value) {
		try {
			UserType.valueOf(value);
			return true;
		} catch (IllegalArgumentException e) {
			return false;
		}
	}


	public void validator(UserManagement user) {
		if (!mobileValidation(user.getMobile())) {
			throw new InvalidParameterException(MessageFormat.format(
					"Mobile number [{0}] should be 9 numbers and start with one of these(77|78|73|71)",
					user.getMobile()));
		}
		if (!userManagmentRepository.findByUsername(user.getUsername(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
			throw new InvalidParameterException(
					MessageFormat.format("Username [{0}] already exist", user.getUsername()));
		}
		if (!userManagmentRepository.findByMobile(user.getMobile(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
			throw new InvalidParameterException(
					MessageFormat.format("Mobile number [{0}] already exist", user.getMobile().toString()));
		}
		if (!isValidUserType(user.getUserType().toString())) {
			throw new InvalidParameterException(MessageFormat.format("UserType [{0}] must be one of {1}",
					user.getUserType().toString(), UserType.values()));
		}
		if (!generalFunctions.isValidStatus(user.getStatus().toString())) {
			throw new InvalidParameterException(MessageFormat.format("UserType [{0}] must be one of {1}",
					user.getUserType().toString(), UserType.values()));
		}
	}

	public String validator(UserManagement user, List<UserManagement> notInserted) {
		
		if (user.getMobile() != null && !mobileValidation(user.getMobile())) {
			notInserted.add(user);
			return MessageFormat.format(
					"Mobile number [{0}] should be 9 numbers and start with one of these(77|78|73|71)",
					user.getMobile());
		}
		if (user.getUsername() != null && !userManagmentRepository.findByUsername(user.getUsername(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
			notInserted.add(user);
			return MessageFormat.format("Username [{0}] already exist", user.getUsername());
		}
		if (user.getMobile() != null &&!userManagmentRepository.findByMobile(user.getMobile(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
			notInserted.add(user);
			return MessageFormat.format("Mobile number [{0}] already exist", user.getMobile().toString());
		}
		if (user.getUserType() != null &&!isValidUserType(user.getUserType().toString())) {
			notInserted.add(user);
			return MessageFormat.format("UserType [{0}] must be one of {1}", user.getUserType().toString(),
					UserType.values());
		}
		if (user.getStatus() != null &&!isValidUserType(user.getStatus().toString())) {
			notInserted.add(user);
			return MessageFormat.format("UserType [{0}] must be one of {1}", user.getUserType().toString(),
					UserType.values());
		}
		return "";
	}
	
	public UserManagement getCurrentUser() {
	    Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    if (principal instanceof UserDetails userDetails) {
	        String username = userDetails.getUsername();
	        return userManagmentRepository.findByUsername(username);
	    }
	    return null;
	}
	
}

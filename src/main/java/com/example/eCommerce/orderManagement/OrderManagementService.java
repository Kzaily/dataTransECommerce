package com.example.eCommerce.orderManagement;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagement;
import com.example.eCommerce.UserManagment.UserManagementFunctions;
import com.example.eCommerce.UserManagment.UserManagementRepository;
import com.example.eCommerce.Utils.GeneralFunctions;

@Service
public class OrderManagementService {

	@Autowired
	OrderManagementFunctions orderManagementFunctions;
	@Autowired
	OrderManagementRepository orderManagementRepository;
	@Autowired
	GeneralFunctions generalFunctions;
	@Autowired
	UserManagementFunctions userManagementFunctions;
	@Autowired
	UserManagementRepository userManagementRepository;

	public List<OrderManagement> post(List<OrderManagement> newOrders) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");

		for (OrderManagement newOrder : newOrders) {

			newOrder.setStatus(eCommerceStatus.valueOf("OPEN"));
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

			if (authentication != null && authentication.getPrincipal() instanceof UserDetails) {
				UserDetails userDetails = (UserDetails) authentication.getPrincipal();
				UserManagement currenctUser = userManagementRepository.findByUsername(userDetails.getUsername());
				newOrder.setUser(currenctUser);
				orderManagementFunctions.validator(newOrder);
			} else
				throw new InvalidParameterException("user not Found");
		}
		List<OrderManagement> inserted = orderManagementRepository.saveAll(newOrders);
		return inserted;

	}

	public Map<String, Object> patch(List<OrderManagement> newOrders) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");

		List<OrderManagement> notInserted = new ArrayList<OrderManagement>();
		List<OrderManagement> toBeInserted = new ArrayList<OrderManagement>();
		Map<String, Object> response = new HashMap<String, Object>();

		List<Object> insertions = new ArrayList<Object>();
		List<Object> noInsertions = new ArrayList<Object>();
		for (OrderManagement newOrder : newOrders) {
			Map<String, Object> responseUser = new HashMap<String, Object>();

			Optional<OrderManagement> existUser = orderManagementRepository.findByIdAndStatus(newOrder.getId(),
					eCommerceStatus.valueOf("DELETED"));

			if (!existUser.isPresent()) {
				notInserted.add(newOrder);
				responseUser.put("user", newOrder);
				responseUser.put("errorMessage", "User Not Found");
				noInsertions.add(responseUser);
				break;
			}
			String exception = orderManagementFunctions.validator(existUser.get(), notInserted);
			if (notInserted.contains(newOrder)) {
				responseUser.put("user", newOrder);
				responseUser.put("errorMessage", exception);
				noInsertions.add(responseUser);
				break;
			} else {
				generalFunctions.copyNonNullProperties(newOrder, existUser.get());
				toBeInserted.add(existUser.get());
				responseUser.put("user", existUser.get());
				insertions.add(responseUser);

			}

		}
		orderManagementRepository.saveAll(toBeInserted);
		response.put("Successful Insert", insertions);
		response.put("Not Successfullt", noInsertions);
		return response;
	}

	public Map<String, Object> delete(List<OrderManagement> users) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		String closedStatus = eCommerceStatus.valueOf("DELETED").toString();
		List<OrderManagement> notInserted = new ArrayList<OrderManagement>();
		List<OrderManagement> toBeInserted = new ArrayList<OrderManagement>();
		Map<String, Object> response = new HashMap<String, Object>();

		List<Object> insertions = new ArrayList<Object>();
		List<Object> noInsertions = new ArrayList<Object>();
		for (OrderManagement newOrder : users) {
			Map<String, Object> responseUser = new HashMap<String, Object>();

			Optional<OrderManagement> existUser = orderManagementRepository.findByIdAndStatus(newOrder.getId(),
					eCommerceStatus.valueOf("DELETED"));

			if (!existUser.isPresent()) {
				notInserted.add(newOrder);
				responseUser.put("user", newOrder);
				responseUser.put("errorMessage", "User Not Found");
				noInsertions.add(responseUser);
				break;
			}
			existUser.get().setStatus(eCommerceStatus.valueOf("DELETED"));
			toBeInserted.add(existUser.get());
			responseUser.put("user", existUser.get());
			insertions.add(responseUser);

		}
		orderManagementRepository.saveAll(toBeInserted);
		response.put("Successful Insert", insertions);
		response.put("Not Successfullt", noInsertions);
		return response;
	}

}

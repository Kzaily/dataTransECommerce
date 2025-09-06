package com.example.eCommerce.productManagement;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagementFunctions;
import com.example.eCommerce.Utils.GeneralFunctions;

@Service
public class ProductManagementService {

	@Autowired
	ProductManagementFunctions productManagementFunctions;
	@Autowired
	ProductManagementRepository productManagementRepository;
	@Autowired
	GeneralFunctions generalFunctions;
	@Autowired
	UserManagementFunctions userManagementFunctions;

	public List<ProductManagement> post(List<ProductManagement> newProducts) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");

		for (ProductManagement newProduct : newProducts) {

			newProduct.setStatus(eCommerceStatus.valueOf("OPEN"));
			productManagementFunctions.validator(newProduct);

		}
		List<ProductManagement> inserted = productManagementRepository.saveAll(newProducts);
		return inserted;
	}

	public Map<String, Object> patch(List<ProductManagement> newProducts) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		
		List<ProductManagement> notInserted = new ArrayList<ProductManagement>();
		List<ProductManagement> toBeInserted = new ArrayList<ProductManagement>();
		Map<String, Object> response = new HashMap<String, Object>();
		
		List<Object> insertions = new ArrayList<Object>();
		List<Object> noInsertions = new ArrayList<Object>();
		for (ProductManagement newProduct : newProducts) {
			Map<String, Object> responseUser = new HashMap<String, Object>();

			Optional<ProductManagement> existUser = productManagementRepository.findByIdAndStatus(newProduct.getId(),eCommerceStatus.valueOf("DELETED"));
			
			if (!existUser.isPresent()) {
				notInserted.add(newProduct);
				responseUser.put("user", newProduct);
				responseUser.put("errorMessage", "User Not Found");
				noInsertions.add(responseUser);
				break;
			}
			String exception = productManagementFunctions.validator(existUser.get(), notInserted);
			if (notInserted.contains(newProduct)) {
				responseUser.put("user", newProduct);
				responseUser.put("errorMessage", exception);
				noInsertions.add(responseUser);
				break;
			} else {
				generalFunctions.copyNonNullProperties(newProduct, existUser.get());
				toBeInserted.add(existUser.get());
				responseUser.put("user", existUser.get());
				insertions.add(responseUser);

			}

		}
		productManagementRepository.saveAll(toBeInserted);
		response.put("Successful Insert", insertions);
		response.put("Not Successfullt", noInsertions);
		return response;
	}
	
	public Map<String, Object> delete(List<ProductManagement> users)
	{

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		String closedStatus = eCommerceStatus.valueOf("DELETED").toString();
		List<ProductManagement> notInserted = new ArrayList<ProductManagement>();
		List<ProductManagement> toBeInserted = new ArrayList<ProductManagement>();
		Map<String, Object> response = new HashMap<String, Object>();
		
		List<Object> insertions = new ArrayList<Object>();
		List<Object> noInsertions = new ArrayList<Object>();
		for (ProductManagement newProduct : users) {
			Map<String, Object> responseUser = new HashMap<String, Object>();

			Optional<ProductManagement> existUser = productManagementRepository.findByIdAndStatus(newProduct.getId(),eCommerceStatus.valueOf("DELETED"));
			
			if (!existUser.isPresent()) {
				notInserted.add(newProduct);
				responseUser.put("user", newProduct);
				responseUser.put("errorMessage", "User Not Found");
				noInsertions.add(responseUser);
				break;
			}
				existUser.get().setStatus(eCommerceStatus.valueOf("DELETED"));
				toBeInserted.add(existUser.get());
				responseUser.put("user", existUser.get());
				insertions.add(responseUser);


		}
		productManagementRepository.saveAll(toBeInserted);
		response.put("Successful Insert", insertions);
		response.put("Not Successfullt", noInsertions);
		return response;
	}

}

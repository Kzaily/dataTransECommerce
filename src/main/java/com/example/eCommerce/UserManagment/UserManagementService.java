package com.example.eCommerce.UserManagment;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.Utils.GeneralFunctions;

@Service
public class UserManagementService {

	@Autowired
	UserManagementFunctions userManagementFunctions;
	@Autowired
	UserManagementRepository userManagementRepository;
	@Autowired
	GeneralFunctions generalFunctions;

	public List<UserManagement> post(List<UserManagement> newUsers) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");

		for (UserManagement newUser : newUsers) {

			newUser.setStatus(eCommerceStatus.valueOf("OPEN"));
			userManagementFunctions.validator(newUser);
			String hashedPassword = userManagementFunctions.hashedPassword(newUser.getPassword());
			newUser.setPassword(hashedPassword);

		}
		List<UserManagement> inserted = userManagementRepository.saveAll(newUsers);
		return inserted;
	}

	public Map<String, Object> patch(List<UserManagement> newUsers) {

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		List<UserManagement> notInserted = new ArrayList<UserManagement>();
		List<UserManagement> toBeInserted = new ArrayList<UserManagement>();
		Map<String, Object> response = new HashMap<String, Object>();
		
		List<Object> insertions = new ArrayList<Object>();
		List<Object> noInsertions = new ArrayList<Object>();
		for (UserManagement newUser : newUsers) {
			Map<String, Object> responseUser = new HashMap<String, Object>();

			Optional<UserManagement> existUser = userManagementRepository.findByIdAndStatus(newUser.getId(),eCommerceStatus.valueOf("DELETED"));
			
			if (!existUser.isPresent()) {
				notInserted.add(newUser);
				responseUser.put("user", newUser);
				responseUser.put("errorMessage", "User Not Found");
				noInsertions.add(responseUser);
				break;
			}
			String exception = userManagementFunctions.validator(existUser.get(), notInserted);
			if (notInserted.contains(newUser)) {
				responseUser.put("user", newUser);
				responseUser.put("errorMessage", exception);
				noInsertions.add(responseUser);
				break;
			} else {
				if(newUser.getPassword() != null)
				{
					newUser.setPassword(userManagementFunctions.hashedPassword(newUser.getPassword()));
				}
				generalFunctions.copyNonNullProperties(newUser, existUser.get());
				toBeInserted.add(existUser.get());
				responseUser.put("user", existUser.get());
				insertions.add(responseUser);

			}

		}
		userManagementRepository.saveAll(toBeInserted);
		response.put("Successful Insert", insertions);
		response.put("Not Successfullt", noInsertions);
		return response;
	}
	
	public Map<String, Object> delete(List<UserManagement> users)
	{

		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		String closedStatus = eCommerceStatus.valueOf("DELETED").toString();
		List<UserManagement> notInserted = new ArrayList<UserManagement>();
		List<UserManagement> toBeInserted = new ArrayList<UserManagement>();
		Map<String, Object> response = new HashMap<String, Object>();
		
		List<Object> insertions = new ArrayList<Object>();
		List<Object> noInsertions = new ArrayList<Object>();
		for (UserManagement newUser : users) {
			Map<String, Object> responseUser = new HashMap<String, Object>();

			Optional<UserManagement> existUser = userManagementRepository.findByIdAndStatus(newUser.getId(),eCommerceStatus.valueOf("DELETED"));
			
			if (!existUser.isPresent()) {
				notInserted.add(newUser);
				responseUser.put("user", newUser);
				responseUser.put("errorMessage", "User Not Found");
				noInsertions.add(responseUser);
				break;
			}
				existUser.get().setStatus(eCommerceStatus.valueOf("DELETED"));
				toBeInserted.add(existUser.get());
				responseUser.put("user", existUser.get());
				insertions.add(responseUser);


		}
		userManagementRepository.saveAll(toBeInserted);
		response.put("Successful Insert", insertions);
		response.put("Not Successfullt", noInsertions);
		return response;
	}

}

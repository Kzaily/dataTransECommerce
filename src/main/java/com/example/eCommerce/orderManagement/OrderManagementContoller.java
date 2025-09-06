package com.example.eCommerce.orderManagement;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagement;
import com.example.eCommerce.UserManagment.UserManagementFunctions;
import com.example.eCommerce.productManagement.ProductManagement;

@Controller
@RequestMapping("/api/orderManagement")
public class OrderManagementContoller {

	@Autowired
	OrderManagementRepository orderManagementRepository;
	@Autowired
	OrderManagementService orderManagementService;
	@Autowired
	OrderManagementFunctions orderManagementFunctions;
	@Autowired
	UserManagementFunctions userManagementFunctions;
	@GetMapping("/")
	public ResponseEntity<List<OrderManagement>> getAll() {
		System.out.println("getAll");
		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");

		List<OrderManagement> results = orderManagementRepository.findAll();
		ResponseEntity<List<OrderManagement>> response = new ResponseEntity(results, HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results, HttpStatus.NOT_FOUND) : response;
	}
	@GetMapping("/get")
	public ResponseEntity<List<UserManagement>>get()
	{
		System.out.println("get");
		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		List<OrderManagement> results =orderManagementRepository.findByStatusNotIn(eCommerceStatus.valueOf("DELETED")	);
		ResponseEntity<List<UserManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@PreAuthorize("hasAuthority('CUSTOMER')")
	@PostMapping("/")
	public ResponseEntity<List<OrderManagement>> post(@RequestBody List<OrderManagement> newUsers) {
		System.out.println("postBatch");
		List<OrderManagement> results = orderManagementService.post(newUsers);
		ResponseEntity<List<OrderManagement>> response = new ResponseEntity(results, HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results, HttpStatus.NOT_FOUND) : response;
	}
	@PreAuthorize("hasAuthority('ADMIN') or hasAuthority('MERCHANT')")
	@PatchMapping("/")
	public ResponseEntity<Map<String, Object>> patch(@RequestBody List<OrderManagement> newUsers) {
		System.out.println("patchBatch");
		Map<String, Object> results = orderManagementService.patch(newUsers);
		ResponseEntity<Map<String, Object>> response = new ResponseEntity(results, HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results, HttpStatus.NOT_FOUND) : response;
	}

	@DeleteMapping("/")
	public ResponseEntity<Map<String, Object>> delete(@RequestBody List<OrderManagement> newUsers) {
		System.out.println("deleteBatch");
		Map<String, Object> results = orderManagementService.delete(newUsers);
		ResponseEntity<Map<String, Object>> response = new ResponseEntity(results, HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results, HttpStatus.NOT_FOUND) : response;
	}

}

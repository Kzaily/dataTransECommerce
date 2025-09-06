package com.example.eCommerce.productManagement;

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


@Controller
@RequestMapping("/api/productManagement")
public class ProductManagementController {
	@Autowired
	ProductManagementRepository productManagementRepository;
	@Autowired
	ProductManagementService productManagementService ;
	@Autowired
	ProductManagementFunctions productManagementFunctions;
	@Autowired
	UserManagementFunctions userManagementFunctions;
	@GetMapping("/")
	public ResponseEntity<List<ProductManagement>>getAll()
	{
		System.out.println("getAll");
		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		
		List<ProductManagement> results = productManagementRepository.findAll();
		ResponseEntity<List<ProductManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@GetMapping("/get")
	public ResponseEntity<List<UserManagement>>get()
	{
		System.out.println("get");
		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		List<ProductManagement> results =productManagementRepository.findByStatusNotIn(eCommerceStatus.valueOf("DELETED")	);
		ResponseEntity<List<UserManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@PreAuthorize("hasAuthority('ADMIN') or hasAuthority('MERCHANT')")
	@PostMapping("/")
	public ResponseEntity<List<ProductManagement>> post( @RequestBody List<ProductManagement>newUsers)
	{
		System.out.println("postBatch");
		List<ProductManagement> results =	productManagementService.post(newUsers);
		ResponseEntity<List<ProductManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@PreAuthorize("hasAuthority('ADMIN') or hasAuthority('MERCHANT')")
	@PatchMapping("/")
	public ResponseEntity<Map<String,Object>> patch( @RequestBody List<ProductManagement>newUsers)
	{
		System.out.println("patchBatch");
		Map<String,Object> results =	productManagementService.patch(newUsers);
		ResponseEntity<Map<String,Object>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@PreAuthorize("hasAuthority('ADMIN') or hasAuthority('MERCHANT')")
	@DeleteMapping("/")
	public ResponseEntity<Map<String,Object>> delete(@RequestBody List<ProductManagement>newUsers)
	{
		System.out.println("deleteBatch");
		Map<String,Object> results =	productManagementService.delete(newUsers);
		ResponseEntity<Map<String,Object>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	
	
}

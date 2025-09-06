package com.example.eCommerce.UserManagment;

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

@Controller
@RequestMapping("/api/userManagement")
public class UserManagementController {
	@Autowired
	UserManagementRepository userManagementRepository;
	@Autowired
	UserManagementService userManagementService ;
	@Autowired
	UserManagementFunctions userManagementFunctions;

	@GetMapping("/")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<List<UserManagement>>getAll()
	{
		System.out.println("getAll");
		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		List<UserManagement> results =userManagementRepository.findAll();
		ResponseEntity<List<UserManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@GetMapping("/get")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<List<UserManagement>>get()
	{
		System.out.println("get");
		if (!userManagementFunctions.userAuthentication())
			throw new InvalidParameterException("the user is not Authorized");
		List<UserManagement> results =userManagementRepository.findByStatusNotIn(eCommerceStatus.valueOf("DELETED")	);
		ResponseEntity<List<UserManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@PostMapping("/")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<List<UserManagement>> post(@RequestBody List<UserManagement>newUsers)
	{
		System.out.println("postBatch");
		List<UserManagement> results =	userManagementService.post(newUsers);
		ResponseEntity<List<UserManagement>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	
	@PatchMapping("/")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<Map<String,Object>> patch( @RequestBody List<UserManagement>newUsers)
	{
		System.out.println("patchBatch");
		Map<String,Object> results =	userManagementService.patch(newUsers);
		ResponseEntity<Map<String,Object>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	@DeleteMapping("/")
	@PreAuthorize("hasAuthority('ADMIN')")
	public ResponseEntity<Map<String,Object>> delete(@RequestBody List<UserManagement>newUsers)
	{
		System.out.println("deleteBatch");
		Map<String,Object> results =	userManagementService.delete(newUsers);
		ResponseEntity<Map<String,Object>> response = new ResponseEntity(results,HttpStatus.OK);
		return results.isEmpty() ? new ResponseEntity(results,HttpStatus.NOT_FOUND) : response;
	}
	
	
}

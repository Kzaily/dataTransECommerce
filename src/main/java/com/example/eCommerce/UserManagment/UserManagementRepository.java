package com.example.eCommerce.UserManagment;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.eCommerce.eCommerceStatus;


@Repository
public interface UserManagementRepository extends JpaRepository<UserManagement, Integer>{
	
	@Query("Select um from UserManagement um where um.username = :username and um.status != :closedStatus")
	public List<UserManagement> findByUsername(String username,eCommerceStatus closedStatus);
	
	@Query("Select um from UserManagement um where um.username = :username")
	public UserManagement findByUsername(String username);
	
	@Query("Select um from UserManagement um where  um.status != :closedStatus")
	public  List<UserManagement> findByStatusNotIn(eCommerceStatus closedStatus);
	
	@Query("Select um from UserManagement um where um.mobile = :mobile and um.status != :closedStatus")
	public List<UserManagement> findByMobile(String mobile,eCommerceStatus closedStatus);
	
	@Query("Select um from UserManagement um where um.id = :id and um.status != :closedStatus")
	public Optional<UserManagement> findByIdAndStatus(Integer id,eCommerceStatus closedStatus);
	
}

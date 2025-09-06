package com.example.eCommerce.productManagement;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserManagement;

@Repository
public interface ProductManagementRepository extends JpaRepository<ProductManagement, Integer> {
	
	@Query("Select pm from ProductManagement pm where pm.name = :name and pm.merchant = :merchant and pm.status != :closedStatus")
	public List<ProductManagement> findByNameAndMerchentAndStatus(String username,String merchant,eCommerceStatus closedStatus);
	
	@Query("Select pm from ProductManagement pm where pm.id = :id and pm.status != :closedStatus")
	public Optional<ProductManagement> findByIdAndStatus(Integer id,eCommerceStatus closedStatus);
	@Query("Select pm from ProductManagement pm where pm.status != :closedStatus")
	public List<ProductManagement> findByStatusNotIn(eCommerceStatus closedStatus);
	
}

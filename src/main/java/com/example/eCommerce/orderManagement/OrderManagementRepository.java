package com.example.eCommerce.orderManagement;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.productManagement.ProductManagement;

@Repository
public interface OrderManagementRepository extends JpaRepository<OrderManagement, Integer>{
	@Query("Select om from OrderManagement om where om.id = :id and om.status != :closedStatus")
	public Optional<OrderManagement> findByIdAndStatus(Integer id,eCommerceStatus closedStatus);
	@Query("Select om from OrderManagement om where om.status != :closedStatus")
	public List<OrderManagement> findByStatusNotIn(eCommerceStatus closedStatus);

}

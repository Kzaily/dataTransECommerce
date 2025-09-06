package com.example.eCommerce.productManagement;

import java.security.InvalidParameterException;
import java.text.MessageFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eCommerce.eCommerceStatus;
import com.example.eCommerce.UserManagment.UserType;
import com.example.eCommerce.Utils.GeneralFunctions;

@Service
public class ProductManagementFunctions {
	@Autowired
	private ProductManagementRepository productManagementRepository;
	@Autowired
	private GeneralFunctions generalFunctions;
	
	public boolean isValidCategory(String value) {
		try {
			Category.valueOf(value);
			return true;
		} catch (IllegalArgumentException e) {
			return false;
		}
	}
	public boolean isValidUnit(String value) {
		try {
			Unit.valueOf(value);
			return true;
		} catch (IllegalArgumentException e) {
			return false;
		}
	}
	
	public void validator(ProductManagement product) {
		if (!productManagementRepository.findByNameAndMerchentAndStatus(product.getName(),product.getMerchant().getId().toString(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
			throw new InvalidParameterException(
					MessageFormat.format("name [{0}] already exist", product.getName()));
		}
//		if (!productManagementRepository.findByMobile(product.getMobile(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
//			throw new InvalidParameterException(
//					MessageFormat.format("Mobile number [{0}] already exist", product.getMobile().toString()));
//		}
		if (!isValidCategory(product.getCategory().toString())) {
			throw new InvalidParameterException(MessageFormat.format("Category [{0}] must be one of {1}",
					product.getCategory().toString(), UserType.values()));
		}
		if (!isValidUnit(product.getUnit().toString())) {
			throw new InvalidParameterException(MessageFormat.format("Unit [{0}] must be one of {1}",
					product.getUnit().toString(), UserType.values()));
		}
		if (!generalFunctions.isValidStatus(product.getStatus().toString())) {
			throw new InvalidParameterException(MessageFormat.format("Status [{0}] must be one of {1}",
					product.getStatus().toString(), UserType.values()));
		}
	}

	public String validator(ProductManagement product, List<ProductManagement> notInserted) {
		
//		if (product.getMobile() != null && !mobileValidation(product.getMobile())) {
//			notInserted.add(product);
//			return MessageFormat.format(
//					"Mobile number [{0}] should be 9 numbers and start with one of these(77|78|73|71)",
//					product.getMobile());
//		}
		if ((product.getName() != null && product.getMerchant() != null)&& !productManagementRepository.findByNameAndMerchentAndStatus(product.getName(),product.getMerchant().getId().toString(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
			notInserted.add(product);
			return MessageFormat.format("Name [{0}] already exist", product.getName());
		}
//		if (product.getMobile() != null &&!productManagementRepository.findByMobile(product.getMobile(),eCommerceStatus.valueOf("DELETED")).isEmpty()) {
//			notInserted.add(product);
//			return MessageFormat.format("Mobile number [{0}] already exist", product.getMobile().toString());
//		}
		if (product.getCategory() != null &&!isValidCategory(product.getCategory().toString())) {
			notInserted.add(product);
			return MessageFormat.format("Category [{0}] must be one of {1}", product.getCategory().toString(),
					UserType.values());
		}
		if (product.getUnit() != null &&!isValidUnit(product.getUnit().toString())) {
			notInserted.add(product);
			return MessageFormat.format("Unit [{0}] must be one of {1}", product.getUnit().toString(),
					UserType.values());
		}
		if (product.getStatus() != null && !generalFunctions.isValidStatus(product.getStatus().toString())) {
			notInserted.add(product);
			return MessageFormat.format("Status [{0}] must be one of {1}", product.getStatus().toString(),
					UserType.values());
		}
		return "";
	}
}

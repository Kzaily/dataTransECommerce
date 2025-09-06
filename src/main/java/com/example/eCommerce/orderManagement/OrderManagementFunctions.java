package com.example.eCommerce.orderManagement;

import java.security.InvalidParameterException;
import java.text.MessageFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eCommerce.UserManagment.UserType;
import com.example.eCommerce.Utils.GeneralFunctions;

@Service
public class OrderManagementFunctions {

	@Autowired
	private OrderManagementRepository orderManagementRepository;
	@Autowired
	private GeneralFunctions generalFunctions;
	
	public void validator(OrderManagement order) {
		if (!generalFunctions.isValidStatus(order.getStatus().toString())) {
			throw new InvalidParameterException(MessageFormat.format("Status [{0}] must be one of {1}",
					order.getStatus().toString(), UserType.values()));
		}
	}

	public String validator(OrderManagement order, List<OrderManagement> notInserted) {
		
		if (order.getStatus() != null && !generalFunctions.isValidStatus(order.getStatus().toString())) {
			notInserted.add(order);
			return MessageFormat.format("Status [{0}] must be one of {1}", order.getStatus().toString(),
					UserType.values());
		}
		return "";
	}


}

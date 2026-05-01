package com.CourierManagement.CourierSystem.Customer;

import java.util.List;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface CustomerService {
    MessageResponse addCustomer(CustomerReqDto req);

    List<CustomerRespDto> getAllCustomers();
    CustomerRespDto getCustomerById(Long id);

        MessageResponse deleteCustomer(Long id);

		MessageResponse updateCustomer(Long id, CustomerReqDto req);

		MessageResponse updateCustomerStatus(Long id, CustomerStatus status);
	

}

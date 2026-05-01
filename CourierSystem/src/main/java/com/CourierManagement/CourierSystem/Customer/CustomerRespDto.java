package com.CourierManagement.CourierSystem.Customer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
	public class CustomerRespDto {

	    private Long customerId;
	    private String customerName;
	    private String customerCode;
	    private String email;
	    private String customerPhone;
	    private String alternatePhone;
	    private String city;
	    private String state;
	    private String pincode;
	    private String country;
	    private CustomerType customerType;
	    private CustomerStatus status;

	    private String companyName;
	    private String branchName;

	    private String message;

	}



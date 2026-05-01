package com.CourierManagement.CourierSystem.Customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CustomerReqDto {

	
	    @NotBlank(message = "Customer name is required")
	    @Size(max = 100, message = "Name can be max 100 characters")
	    private String customerName;

	    @NotBlank(message = "Customer code is required")
	    @Size(max = 50, message = "Code can be max 50 characters")
	    private String customerCode;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Invalid email format")
	    private String email;

	    @NotBlank(message = "Phone number is required")
	    @Pattern(regexp = "\\+?\\d{10,15}", message = "Invalid phone number")
	    private String customerPhone;

	    @Pattern(regexp = "\\+?\\d{10,15}", message = "Invalid alternate phone number")
	    private String alternatePhone;

	    @NotBlank(message = "Address Line 1 is required")
	    @Size(max = 250, message = "Address can be max 250 characters")
	    private String addressLine1;

	    @Size(max = 250, message = "Address can be max 250 characters")
	    private String addressLine2;

	    @NotBlank(message = "City is required")
	    @Size(max = 50)
	    private String city;

	    @NotBlank(message = "State is required")
	    @Size(max = 50)
	    private String state;

	    @NotBlank(message = "Pincode is required")
	    @Size(max = 10)
	    private String pincode;

	    @NotBlank(message = "Country is required")
	    @Size(max = 50)
	    private String country;

	    @Size(max = 15)
	    private String gstNumber;

	    @Size(max = 10)
	    private String panNumber;

	    @NotNull(message = "Customer type is required")
	    private CustomerType customerType;

	    @NotNull(message = "Customer status is required")
	    private CustomerStatus status;

	    @NotNull(message = "Company ID is required")
	    private Long companyId;

	    @NotNull(message = "Branch ID is required")
	    private Long branchId;

		public String getCustomerName() {
			return customerName;
		}

		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}

		public String getCustomerCode() {
			return customerCode;
		}

		public void setCustomerCode(String customerCode) {
			this.customerCode = customerCode;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getCustomerPhone() {
			return customerPhone;
		}

		public void setCustomerPhone(String customerPhone) {
			this.customerPhone = customerPhone;
		}

		public String getAlternatePhone() {
			return alternatePhone;
		}

		public void setAlternatePhone(String alternatePhone) {
			this.alternatePhone = alternatePhone;
		}

		public String getAddressLine1() {
			return addressLine1;
		}

		public void setAddressLine1(String addressLine1) {
			this.addressLine1 = addressLine1;
		}

		public String getAddressLine2() {
			return addressLine2;
		}

		public void setAddressLine2(String addressLine2) {
			this.addressLine2 = addressLine2;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getState() {
			return state;
		}

		public void setState(String state) {
			this.state = state;
		}

		public String getPincode() {
			return pincode;
		}

		public void setPincode(String pincode) {
			this.pincode = pincode;
		}

		public String getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}

		public String getGstNumber() {
			return gstNumber;
		}

		public void setGstNumber(String gstNumber) {
			this.gstNumber = gstNumber;
		}

		public String getPanNumber() {
			return panNumber;
		}

		public void setPanNumber(String panNumber) {
			this.panNumber = panNumber;
		}

		public CustomerType getCustomerType() {
			return customerType;
		}

		public void setCustomerType(CustomerType customerType) {
			this.customerType = customerType;
		}

		public CustomerStatus getStatus() {
			return status;
		}

		public void setStatus(CustomerStatus status) {
			this.status = status;
		}

		public Long getCompanyId() {
			return companyId;
		}

		public void setCompanyId(Long companyId) {
			this.companyId = companyId;
		}

		public Long getBranchId() {
			return branchId;
		}

		public void setBranchId(Long branchId) {
			this.branchId = branchId;
		}
	    
	    
	    

	}

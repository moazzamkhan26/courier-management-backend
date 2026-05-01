package com.CourierManagement.CourierSystem.Employee;

import jakarta.validation.constraints.*;

public class EmployeeReqDto {
    @NotNull(message = "Name should be written")
    @Size(max = 30)
    private String firstName;

    @NotNull(message = "email should be filled")
    @Size(max = 50)
    private String email;

    @NotNull(message = "Phone is mandatory")
    @Pattern(regexp = "\\+?\\d{10,15}")
    private String phone;

    @NotNull(message = "Gender should be filled ")
    private EmployeeGender employeeGender;

    @NotNull(message = "Employee type is required")
    private EmployeeType employeeType;

    @NotNull(message = "address is required")
    @Size(max=100)
    private String address;

    @NotNull(message = "company Id is required")
    private Long companyId;

    @NotNull(message = "AADHAAR is Required")
    private Long aadharId;

    @NotNull(message = "branch Id is required")
    private Long branchId;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public EmployeeGender getEmployeeGender() {
		return employeeGender;
	}

	public void setEmployeeGender(EmployeeGender employeeGender) {
		this.employeeGender = employeeGender;
	}

	public EmployeeType getEmployeeType() {
		return employeeType;
	}

	public void setEmployeeType(EmployeeType employeeType) {
		this.employeeType = employeeType;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	public Long getAadharId() {
		return aadharId;
	}

	public void setAadharId(Long aadharId) {
		this.aadharId = aadharId;
	}

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

    
}

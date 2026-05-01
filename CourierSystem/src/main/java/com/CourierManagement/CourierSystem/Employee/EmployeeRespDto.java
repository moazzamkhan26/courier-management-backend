package com.CourierManagement.CourierSystem.Employee;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor 
@Builder
public class EmployeeRespDto {

	     private Long employeeId;
	     private String firstName;
	     String address;
	     private String email;
	     private String phone;
	     private String role;
	     private Double salary;
	     private String status;
	     private LocalDate joiningDate;
	     private EmployeeGender employeeGender;
	     private EmployeeType employeeType;
	     private EmployeeStatus employeeStatus;
	
	
	
	
}

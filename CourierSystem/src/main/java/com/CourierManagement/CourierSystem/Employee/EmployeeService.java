package com.CourierManagement.CourierSystem.Employee;

import java.util.List;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface EmployeeService {
	 MessageResponse addEmployee(EmployeeReqDto reqDto);

	    List<EmployeeRespDto> getAllEmployees();
	    EmployeeRespDto getEmployeeById(Long id);

	        MessageResponse deleteEmployee(Long id);

	        
	    	MessageResponse updateEmployeeStatus(Long id, EmployeeStatus status);

			MessageResponse updateEmployee(Long id, EmployeeReqDto reqDto);

		
}

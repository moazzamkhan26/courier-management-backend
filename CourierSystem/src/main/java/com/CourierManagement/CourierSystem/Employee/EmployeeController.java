package com.CourierManagement.CourierSystem.Employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

@RestController
@RequestMapping("/api/Employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/create")
	public ResponseEntity<MessageResponse> addBranch(@RequestBody EmployeeReqDto reqDto) {
    	MessageResponse response = employeeService.addEmployee(reqDto);
        return ResponseEntity.ok(response);
	}	
	
	@GetMapping
	    public ResponseEntity<List<EmployeeRespDto>> getAllEmployees() {
	        List<EmployeeRespDto> employees = employeeService.getAllEmployees();
	        return ResponseEntity.ok(employees);
	    }


	    @GetMapping("/{id}")
	    public ResponseEntity<EmployeeRespDto> getEmployeeById(@PathVariable Long id) {
	        EmployeeRespDto employee = employeeService.getEmployeeById(id);
	        return ResponseEntity.ok(employee);
	    }
	  @PutMapping("/{id}")
	    public ResponseEntity<MessageResponse> updateEmployee(
	            @PathVariable Long id,
	            @RequestBody EmployeeReqDto reqDto) {
	        MessageResponse updated = employeeService.updateEmployee(id, reqDto);
	        return ResponseEntity.ok(updated);
	    }

	    
	    @PatchMapping("/{id}/status")
	    public ResponseEntity<MessageResponse> updateEmployeeStatus(
	            @PathVariable Long id,
	            @RequestParam EmployeeStatus status) {
	        MessageResponse updated = employeeService.updateEmployeeStatus(id, status);
	        return ResponseEntity.ok(updated);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
	        employeeService.deleteEmployee(id);
	        return ResponseEntity.ok("Employee deleted successfully");
	    }
	}
	


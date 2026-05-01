package com.CourierManagement.CourierSystem.Customer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/Customer")
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/create")
	 public ResponseEntity<?> addCustomer(@Valid @RequestBody CustomerReqDto customerReqDto) {
        MessageResponse createdCustomer = customerService.addCustomer(customerReqDto);
        return ResponseEntity.ok(createdCustomer);
    }

    @GetMapping
    public ResponseEntity<?> getAllCompanies() {
        try {
            List<CustomerRespDto> customers = customerService.getAllCustomers();
            return ResponseEntity.ok(customers);
        } catch (Exception ex) {
       
        	return buildErrorResponse(ex);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        try {
            CustomerRespDto customer = customerService.getCustomerById(id);
            return ResponseEntity.ok(customer);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id,
                                           @Valid @RequestBody CustomerReqDto customerReqDto) {
        try {
            MessageResponse updated = customerService.updateCustomer(id, customerReqDto);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam CustomerStatus status) {
        try {
            MessageResponse updated = customerService.updateCustomerStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        try {
            customerService.deleteCustomer(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Customer with ID " + id + " soft-deleted successfully!");
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    // Helper method to build error response
    private ResponseEntity<Map<String, String>> buildErrorResponse(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
	
	
}

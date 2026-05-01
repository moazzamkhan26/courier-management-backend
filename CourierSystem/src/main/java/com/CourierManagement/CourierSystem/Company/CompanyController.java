package com.CourierManagement.CourierSystem.Company;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping
    public ResponseEntity<?> addCompany(@Valid @RequestBody CompanyReqDto companyReqDto) {
        MessageResponse createdCompany = companyService.addCompany(companyReqDto);
        return ResponseEntity.ok(createdCompany);
    }

    @GetMapping
    public ResponseEntity<?> getAllCompanies() {
        try {
            List<CompanyRespDto> companies = companyService.getAllCompanies();
            return ResponseEntity.ok(companies);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCompanyById(@PathVariable Long id) {
        try {
            CompanyRespDto company = companyService.getCompanyById(id);
            return ResponseEntity.ok(company);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCompany(@PathVariable Long id,
                                           @Valid @RequestBody CompanyReqDto companyReqDto) {
        try {
            MessageResponse updated = companyService.updateCompany(id, companyReqDto);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam CompanyStatus status) {
        try {
            MessageResponse updated = companyService.updateCompanyStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Long id) {
        try {
            companyService.deleteCompany(id);
            Map<String, String> response = new HashMap<>();
            response.put(" deleted successfully!" , null);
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

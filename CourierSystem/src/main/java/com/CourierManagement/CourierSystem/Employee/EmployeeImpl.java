package com.CourierManagement.CourierSystem.Employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Branch.BranchRepo;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.Company.CompanyRepo;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

import java.util.List;

@Service
public class EmployeeImpl implements EmployeeService {

    @Autowired private EmployeeRepo employeeRepo;
    @Autowired private CompanyRepo companyRepo;
    @Autowired private BranchRepo branchRepo;

    @Override
    public MessageResponse addEmployee(EmployeeReqDto reqDto) {
        CompanyEntity company = companyRepo.findById(reqDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + reqDto.getCompanyId()));

        BranchEntity branch = branchRepo.findById(reqDto.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found with ID: " + reqDto.getBranchId()));

        EmployeeEntity employee = EmployeeMapper.toEntity(reqDto, company, branch);
        employeeRepo.save(employee);
        return new MessageResponse("Employee created successfully");
    }

    // GET ALL
    @Override
    public List<EmployeeRespDto> getAllEmployees() {
    	return EmployeeMapper.toDtoList(
    	        employeeRepo.findAll().stream()
    	                .filter(e -> Boolean.TRUE.equals(e.getActive())) // ✅ FIX
    	                .toList()
    	);
    }

    // GET BY ID
    @Override
    public EmployeeRespDto getEmployeeById(Long id) {
        EmployeeEntity employee = employeeRepo.findById(id)
                .filter(EmployeeEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

        return EmployeeMapper.toDto(employee);
    }

    // UPDATE
    @Override
    public MessageResponse updateEmployee(Long id, EmployeeReqDto reqDto) {
        EmployeeEntity employee = employeeRepo.findById(id)
                .filter(EmployeeEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

        CompanyEntity company = companyRepo.findById(reqDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + reqDto.getCompanyId()));

        BranchEntity branch = branchRepo.findById(reqDto.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found with ID: " + reqDto.getBranchId()));

        EmployeeMapper.updateEntity(employee, reqDto, company, branch);
        employeeRepo.save(employee);

        return new MessageResponse("Employee updated successfully");
    }

    // UPDATE STATUS
    @Override
    public MessageResponse updateEmployeeStatus(Long id, EmployeeStatus status) {
        EmployeeEntity employee = employeeRepo.findById(id)
                .filter(EmployeeEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

        employee.setEmployeeStatus(status);
        employeeRepo.save(employee);

        return new MessageResponse("Employee status updated successfully");
    }

    // SOFT DELETE
    @Override
    public MessageResponse deleteEmployee(Long id) {
        EmployeeEntity employee = employeeRepo.findById(id)
                .filter(EmployeeEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

        employee.softDelete();
        employeeRepo.save(employee);

        return new MessageResponse("Employee deleted successfully");
    }
}

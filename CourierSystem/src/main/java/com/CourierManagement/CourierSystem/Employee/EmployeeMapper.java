package com.CourierManagement.CourierSystem.Employee;

import java.util.List;
import java.util.stream.Collectors;

import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;

public class EmployeeMapper {

    public static EmployeeEntity toEntity(EmployeeReqDto dto, CompanyEntity company, BranchEntity branch) {
        EmployeeEntity employee = new EmployeeEntity();

        employee.setFirstName(dto.getFirstName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setEmployeeGender(dto.getEmployeeGender());
        employee.setEmployeeType(dto.getEmployeeType());
        employee.setAddress(dto.getAddress());
        employee.setBranch(branch);

        return employee; // No need to set any soft delete flags
    }

    public static void updateEntity(EmployeeEntity employee, EmployeeReqDto dto,
                                    CompanyEntity company, BranchEntity branch) {

        employee.setFirstName(dto.getFirstName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setEmployeeGender(dto.getEmployeeGender());
        employee.setEmployeeType(dto.getEmployeeType());
        employee.setAddress(dto.getAddress());
        employee.setBranch(branch);
    }

    public static EmployeeRespDto toDto(EmployeeEntity employee) {
        return EmployeeRespDto.builder()
                .employeeId(employee.getEmployeeId())
                .firstName(employee.getFirstName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .employeeGender(employee.getEmployeeGender())
                .employeeType(employee.getEmployeeType())
                .address(employee.getAddress())
                .employeeStatus(employee.getEmployeeStatus())
                .build();
    }

    public static List<EmployeeRespDto> toDtoList(List<EmployeeEntity> employees) {
        return employees.stream()
                .filter(EmployeeEntity::getActive)   // Soft delete filter
                .map(EmployeeMapper::toDto)
                .collect(Collectors.toList());
    }
}

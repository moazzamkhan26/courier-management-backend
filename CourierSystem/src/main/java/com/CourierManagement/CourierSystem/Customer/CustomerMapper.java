package com.CourierManagement.CourierSystem.Customer;

import java.util.List;
import java.util.stream.Collectors;

import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;

public class CustomerMapper {

    // CREATE
    public static CustomerEntity toEntity(CustomerReqDto dto, CompanyEntity company, BranchEntity branch) {
        CustomerEntity customer = new CustomerEntity();

        customer.setCustomerName(dto.getCustomerName());
        customer.setCustomerCode(dto.getCustomerCode());
        customer.setEmail(dto.getEmail());
        customer.setCustomerPhone(dto.getCustomerPhone());
        customer.setAlternatePhone(dto.getAlternatePhone());
        customer.setAddressLine1(dto.getAddressLine1());
        customer.setAddressLine2(dto.getAddressLine2());
        customer.setCity(dto.getCity());
        customer.setState(dto.getState());
        customer.setPincode(dto.getPincode());
        customer.setCountry(dto.getCountry());
        customer.setGstNumber(dto.getGstNumber());
        customer.setPanNumber(dto.getPanNumber());
        customer.setCustomerType(dto.getCustomerType());
        customer.setStatus(dto.getStatus());

        customer.setCompany(company);
        customer.setBranch(branch);

        customer.setActive(true);     // BaseEntity field

        return customer;
    }

    // UPDATE
    public static void updateEntity(CustomerEntity customer, CustomerReqDto dto,
                                    CompanyEntity company, BranchEntity branch) {

        customer.setCustomerName(dto.getCustomerName());
        customer.setCustomerCode(dto.getCustomerCode());
        customer.setEmail(dto.getEmail());
        customer.setCustomerPhone(dto.getCustomerPhone());
        customer.setAlternatePhone(dto.getAlternatePhone());
        customer.setAddressLine1(dto.getAddressLine1());
        customer.setAddressLine2(dto.getAddressLine2());
        customer.setCity(dto.getCity());
        customer.setState(dto.getState());
        customer.setPincode(dto.getPincode());
        customer.setCountry(dto.getCountry());
        customer.setGstNumber(dto.getGstNumber());
        customer.setPanNumber(dto.getPanNumber());
        customer.setCustomerType(dto.getCustomerType());
        customer.setStatus(dto.getStatus());

        customer.setCompany(company);
        customer.setBranch(branch);
    }

    // TO DTO
    public static CustomerRespDto toDto(CustomerEntity customer) {
        return CustomerRespDto.builder()
                .customerId(customer.getCustomerId())
                .customerName(customer.getCustomerName())
                .customerCode(customer.getCustomerCode())
                .status(customer.getStatus())
                .build();
    }

    // LIST DTO
    public static List<CustomerRespDto> toDtoList(List<CustomerEntity> customers) {
        return customers.stream()
                .filter(CustomerEntity::getActive)   // Filter active only
                .map(CustomerMapper::toDto)
                .collect(Collectors.toList());
    }
}

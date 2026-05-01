package com.CourierManagement.CourierSystem.Customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Branch.BranchRepo;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.Company.CompanyRepo;
import com.CourierManagement.CourierSystem.Delivery.DeliveryEntity;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

import java.util.List;

@Service
public class CustomerImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private BranchRepo branchRepo;

   
    @Override
    public MessageResponse addCustomer(CustomerReqDto req) {

        CompanyEntity company = companyRepo.findById(req.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + req.getCompanyId()));

        BranchEntity branch = branchRepo.findById(req.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found with ID: " + req.getBranchId()));

        CustomerEntity customer = CustomerMapper.toEntity(req, company, branch);
        customerRepo.save(customer);

        return new MessageResponse("Customer created successfully");
    }

    @Override
    public List<CustomerRespDto> getAllCustomers() {
        return CustomerMapper.toDtoList(
                customerRepo.findAll()
                        .stream()
                        .filter(CustomerEntity::getActive)
                        .toList()
        );
    }

    @Override
    public CustomerRespDto getCustomerById(Long id) {

        CustomerEntity customer = customerRepo.findById(id)
        		.filter(CustomerEntity::getActive) 
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));

        return CustomerMapper.toDto(customer);
    }
  
    @Override
    public MessageResponse updateCustomer(Long id, CustomerReqDto req) {

        CustomerEntity customer = customerRepo.findById(id)
                .filter(CustomerEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));

        CompanyEntity company = companyRepo.findById(req.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + req.getCompanyId()));

        BranchEntity branch = branchRepo.findById(req.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found with ID: " + req.getBranchId()));

        CustomerMapper.updateEntity(customer, req, company, branch);

        customerRepo.save(customer);

        return new MessageResponse("Customer updated successfully");
    }

    @Override
    public MessageResponse updateCustomerStatus(Long id, CustomerStatus status) {

        CustomerEntity customer = customerRepo.findById(id)
                .filter(CustomerEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));

        customer.setStatus(status);
        customerRepo.save(customer);

        return new MessageResponse("Customer status updated successfully");
    }

   @Override
    public MessageResponse deleteCustomer(Long id) {

        CustomerEntity customer = customerRepo.findById(id)
        		.filter(CustomerEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));

        customer.softDelete();
        customerRepo.save(customer);

        return new MessageResponse("Customer deleted successfully");
    }
}

package com.CourierManagement.CourierSystem.Company;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

@Service
public class CompanyImpl implements CompanyService {

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private CompanyMapper companyMapper;

    @Override
    
    public MessageResponse addCompany(CompanyReqDto reqDto) {
        CompanyEntity company = companyMapper.toEntity(reqDto);
        companyRepo.save(company);
        return new MessageResponse("Company created successfully");
    }

    @Override
    public List<CompanyRespDto> getAllCompanies() {
        return companyRepo.findAll().stream()
                .filter(CompanyEntity::getActive)   // FIXED
                .map(companyMapper::toDto)
                .toList();
    }

    @Override
    public CompanyRespDto getCompanyById(Long id) {
        CompanyEntity company = companyRepo.findById(id)
                .filter(CompanyEntity::getActive)   // FIXED
                .orElseThrow(() -> new RuntimeException("Company not found"));
        return companyMapper.toDto(company);
    }

    @Override
    public MessageResponse updateCompany(long id, CompanyReqDto reqDto) {
        CompanyEntity company = companyRepo.findById(id)
                .filter(CompanyEntity::getActive)   // FIXED
                .orElseThrow(() -> new RuntimeException("Company not found"));

        company.setCompanyName(reqDto.companyName());
        company.setEmail(reqDto.email());
        company.setPhone(reqDto.phone());
        company.setRegisteredAddress(reqDto.registeredAddress());
        company.setOfficeAddress(reqDto.officeAddress());
        company.setCity(reqDto.city());
        company.setState(reqDto.state());
        company.setPinCode(reqDto.pinCode());
        company.setCountry(reqDto.country());
        company.setWebsite(reqDto.website());
        company.setGstNumber(reqDto.gstNumber());
        company.setCinNumber(reqDto.cinNumber());
        company.setPanNumber(reqDto.panNumber());
        company.setCompanyType(reqDto.companyType());
        company.setStatus(reqDto.status());

        companyRepo.save(company);

        return new MessageResponse("Company updated successfully");
    }

    @Override
    public MessageResponse updateCompanyStatus(Long id, CompanyStatus status) {
        CompanyEntity company = companyRepo.findById(id)
                .filter(CompanyEntity::getActive)   // FIXED
                .orElseThrow(() -> new RuntimeException("Company not found"));

        company.setStatus(status);
        companyRepo.save(company);

        return new MessageResponse("Company status updated successfully");
    }

    @Override
    public MessageResponse deleteCompany(Long id) {
        CompanyEntity company = companyRepo.findById(id)
                .filter(CompanyEntity::getActive)   // FIXED
                .orElseThrow(() -> new RuntimeException("Company not found"));

        company.softDelete();  // Soft Delete
        companyRepo.save(company);

        return new MessageResponse("Company deleted successfully");
    }
}

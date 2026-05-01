package com.CourierManagement.CourierSystem.Company;

import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public CompanyEntity toEntity(CompanyReqDto dto) {
        if (dto == null) return null;

        CompanyEntity company = new CompanyEntity();
        company.setCompanyName(dto.companyName());
        company.setRegisteredAddress(dto.registeredAddress());
        company.setOfficeAddress(dto.officeAddress());
        company.setCity(dto.city());
        company.setState(dto.state());
        company.setPinCode(dto.pinCode());
        company.setCountry(dto.country());
        company.setPhone(dto.phone());
        company.setEmail(dto.email());
        company.setWebsite(dto.website());
        company.setGstNumber(dto.gstNumber());
        company.setCinNumber(dto.cinNumber());
        company.setPanNumber(dto.panNumber());
        company.setCompanyType(dto.companyType());
        company.setStatus(dto.status());

        // BaseEntity fields
        company.setActive(true);
        company.setDeletedAt(null);

        return company;
    }

    public CompanyRespDto toDto(CompanyEntity company) {
        if (company == null) return null;

        return new CompanyRespDto(
                company.getCompanyId(),
                company.getCompanyName(),
                company.getRegisteredAddress(),
                company.getStatus().name(),
                company.getActive(),         // Boolean
                company.getDeletedAt(),      // LocalDateTime
                company.getCreatedAt(),
                company.getUpdatedAt()
        );
    }
}

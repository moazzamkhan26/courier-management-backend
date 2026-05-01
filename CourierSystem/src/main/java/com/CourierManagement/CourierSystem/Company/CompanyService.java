package com.CourierManagement.CourierSystem.Company;

import java.util.List;

import com.CourierManagement.CourierSystem.payload.MessageResponse;


public interface CompanyService {
    MessageResponse addCompany(CompanyReqDto reqDto);

    List<CompanyRespDto> getAllCompanies();
    
    CompanyRespDto getCompanyById(Long id);

    MessageResponse updateCompany(long id, CompanyReqDto reqDto);
//    CompanyRespDto updateCompanyStatus(Long id, String status);

    MessageResponse deleteCompany(Long id);

	MessageResponse updateCompanyStatus(Long id, CompanyStatus status);

		
}

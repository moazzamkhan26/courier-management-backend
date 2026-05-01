package com.CourierManagement.CourierSystem.Company;


import java.time.LocalDateTime;

public record CompanyRespDto(
        Long companyId,
        String companyName,
        String registeredAddress,
        String status,
        Boolean active,
        LocalDateTime deletedAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}


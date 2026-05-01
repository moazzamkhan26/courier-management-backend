package com.CourierManagement.CourierSystem.Company;

import jakarta.validation.constraints.*;

public record CompanyReqDto(

        @NotBlank(message = "Company name is mandatory")
        @Size(max = 100, message = "Company name must be at most 100 characters")
        String companyName,

        @NotBlank(message = "Registered address is mandatory")
        @Size(max = 250, message = "Address must be at most 250 characters")
        String registeredAddress,

        @Size(max = 250, message = "Office address must be at most 250 characters")
        String officeAddress,

        @NotBlank(message = "City is mandatory")
        @Size(max = 50, message = "City must be at most 50 characters")
        String city,

        @NotBlank(message = "State is mandatory")
        @Size(max = 50, message = "State must be at most 50 characters")
        String state,

        @NotNull(message = "Pin code is mandatory")
        @Digits(integer = 6, fraction = 0, message = "Pin code must be numeric and up to 6 digits")
        Long pinCode,

        @NotBlank(message = "Country is mandatory")
        @Size(max = 50)
        String country,

        @NotBlank(message = "Phone is mandatory")
        @Pattern(regexp = "\\+?\\d{10,15}", message = "Phone must be numeric and valid")
        String phone,

        @NotBlank(message = "Email is mandatory")
        @Email(message = "Email should be valid")
        String email,

        @Size(max = 100)
        String website,

        @Size(max = 15)
        String gstNumber,

        @Size(max = 21)
        String cinNumber,

        @Size(max = 10)
        String panNumber,

        @NotNull(message = "Company type is mandatory")
        CompanyType companyType,

        @NotNull(message = "Status is mandatory")
        CompanyStatus status
        
        
        

) {}

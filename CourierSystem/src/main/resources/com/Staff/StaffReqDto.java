package com.CourierManagement.CourierSystem.Staff;

import lombok.Data;

@Data
public class StaffReqDto {
    private String staffName;
    private String email;
    private String password;
    private long companyId; 
    private String companyName;
	
}

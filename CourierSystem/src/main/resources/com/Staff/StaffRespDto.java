package com.CourierManagement.CourierSystem.Staff;

import lombok.Data;

@Data
public class StaffRespDto {
    private long staffId;
    private String staffName;
    private String email;
    private long companyId;
    private String companyName;
}

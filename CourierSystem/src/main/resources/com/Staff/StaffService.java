package com.CourierManagement.CourierSystem.Staff;

import java.util.List;

public interface StaffService {

    StaffEntity addStaff(StaffEntity staff);
    List<StaffEntity> getAllStaff();
    StaffEntity getStaffById(Long Id);
    void deleteStaff(Long Id);
    StaffEntity updateStaffStatus(long id, String status);
}

package com.CourierManagement.CourierSystem.Staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffImpl implements StaffService {

    @Autowired
    private StaffRepo staffRepo;

    @Override
    public StaffEntity addStaff(StaffEntity staff) {
        return staffRepo.save(staff);
    }

    @Override
    public List<StaffEntity> getAllStaff() {
        return staffRepo.findAll();
    }

    @Override
    public StaffEntity getStaffById(Long id) {
        return staffRepo.findById(id).orElse(null);
    }

    @Override
    public void deleteStaff(Long id) {
        staffRepo.deleteById(id);
    }

    @Override
    public StaffEntity updateStaffStatus(long id, String status) {
		return null;
       
       
    }
}

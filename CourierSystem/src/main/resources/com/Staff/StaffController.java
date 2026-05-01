package com.CourierManagement.CourierSystem.Staff;

import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.Company.CompanyRepo;
import com.CourierManagement.CourierSystem.User.UserEntity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @Autowired
    private CompanyRepo companyRepo;

    // Add new staff
    @PostMapping("/add")
    public StaffEntity addStaff(@RequestBody StaffEntity staff) {
        return staffService.addStaff(staff);
    }

    // Get all couriers
    @GetMapping("/all")
    public List<StaffEntity> getAllStaff() {
        return staffService.getAllStaff();
    }

    // Update courier status
    @PutMapping("/update/{id}")
    public StaffEntity updateStaffStatus(@PathVariable long id, @RequestBody String status) {
        return staffService.updateStaffStatus(id, status);
    }

    // Delete a courier
    @DeleteMapping("/delete/{id}")
    public String deleteStaff(@PathVariable long id) {
        staffService.deleteStaff(id);
        return "Staff with ID " + id + " deleted successfully!";
    }
}


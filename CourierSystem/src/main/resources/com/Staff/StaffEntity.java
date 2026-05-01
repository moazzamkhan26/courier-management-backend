package com.CourierManagement.CourierSystem.Staff;

import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class StaffEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long staffId;

    private String staffName;
    private String email;
    private String password;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private CompanyEntity company;
}

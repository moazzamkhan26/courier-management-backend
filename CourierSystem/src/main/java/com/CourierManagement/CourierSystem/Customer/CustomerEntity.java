package com.CourierManagement.CourierSystem.Customer;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.Shipment.ShipmentEntity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "customer")
public class CustomerEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String customerName;
    private String customerCode;
    private String email;
    private String customerPhone;

    private String addressLine1;
    private String city;
    private String state;
    private String pincode;
    
    @Column(length = 15)
    private String alternatePhone;

    @Column(length = 250)
    private String addressLine2;


    @Column(length = 50, nullable = false)
    private String country;

    @Column(length = 15)
    private String gstNumber;
    
    @Column(length = 15)
    private String panNumber;


    @Enumerated(EnumType.STRING)
    private CustomerType customerType;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private CompanyEntity company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private BranchEntity branch;

    @OneToMany(mappedBy = "customer")
    private List<ShipmentEntity> shipments;
}
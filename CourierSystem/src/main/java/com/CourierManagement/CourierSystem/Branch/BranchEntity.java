package com.CourierManagement.CourierSystem.Branch;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.Employee.EmployeeEntity;
import com.CourierManagement.CourierSystem.Shipment.ShipmentEntity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "branch")
public class BranchEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;

    @NotBlank
    @Size(max = 100)
    private String branchName;

    @NotBlank
    private String branchCity;

    @NotBlank
    private String branchState;

    @Enumerated(EnumType.STRING)
    private BranchStatus branchStatus = BranchStatus.ACTIVE;

    private String address;

    @NotBlank
    private String branchPhone;
    
    @Column(name = "company_name", nullable = false)
    private String companyName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.PERSIST)
    @JsonIgnore
    private List<EmployeeEntity> employees;

    // ✅ FIXED
    @OneToMany(mappedBy = "sourceBranch")
    @JsonIgnore
    private List<ShipmentEntity> sourceShipments;

    @OneToMany(mappedBy = "destinationBranch")
    @JsonIgnore
    private List<ShipmentEntity> destinationShipments;
}
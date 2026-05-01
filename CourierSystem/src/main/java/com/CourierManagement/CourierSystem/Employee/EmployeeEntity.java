package com.CourierManagement.CourierSystem.Employee;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Branch.BranchEntity;

import jakarta.persistence.*;  
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employee")
public class EmployeeEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "phone", nullable = false, unique = true, length = 15)
    private String phone;

    @Column(name = "address", length = 250)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_type")
    private EmployeeType employeeType;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_status")
    private EmployeeStatus employeeStatus;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 10)
    private EmployeeGender employeeGender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "joining_date")
    private LocalDate joiningDate;

    @Column(name = "role", length = 50)
    private String role;

    @Column(name = "salary")
    private Double salary;

   @Column(name = "company_id")
    private Long companyId;

    @Column(name = "aadhaar_number", unique = true, length = 12)
    private Long aadhaarId;

    @Column(name = "experience", length = 50)
    private String experience;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_deleted")
    private Boolean isDeleted;
    
    @ManyToOne
    @JoinColumn(name = "branch_id")
    private BranchEntity branch;

    
    
    
}

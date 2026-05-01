package com.CourierManagement.CourierSystem.Company;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table(
    name = "company",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "companyName"),
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "phone"),
        @UniqueConstraint(columnNames = "gstNumber"),
        @UniqueConstraint(columnNames = "cinNumber"),
        @UniqueConstraint(columnNames = "panNumber")
    }
)
public class CompanyEntity extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long companyId;

    @NotBlank(message = "Company name is mandatory")
    @Size(max = 100)
    private String companyName;

    @NotBlank
    @Size(max = 250)
    private String registeredAddress;

    @Size(max = 250)
    private String officeAddress;

    @NotBlank
    @Size(max = 50)
    private String city;

    @NotBlank
    @Size(max = 50)
    private String state;

    @NotNull
    @Digits(integer = 6, fraction = 0)
    private Long pinCode;

    @NotBlank
    @Size(max = 50)
    private String country = "India";

    @Column(nullable = true)
    private String phone;

    @NotBlank
    @Email
    private String email;

    @Size(max = 100)
    private String website;

    @Size(max = 15)
    private String gstNumber;

    @Size(max = 25)
    private String cinNumber;

    @Size(max = 10)
    private String panNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;

    @NotNull
    @Enumerated(EnumType.STRING)
    private CompanyStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<BranchEntity> branches;
}
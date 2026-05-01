package com.CourierManagement.CourierSystem.Branch;

import jakarta.validation.constraints.*;

public class BranchReqDto {

    @NotBlank @Size(max = 100)
    private String branchName;

    @NotBlank @Size(max = 50)
    private String branchCity;

    @NotBlank @Size(max = 120)
    private String address;

    @NotNull
    private BranchStatus status;

    @NotBlank @Pattern(regexp = "\\+?\\d{10,15}")
    private String branchPhone;

    @NotBlank @Size(max = 50)
    private String branchState;

    private long companyId;

    // Getters & Setters
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getBranchCity() { return branchCity; }
    public void setBranchCity(String branchCity) { this.branchCity = branchCity; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public BranchStatus getStatus() { return status; }
    public void setStatus(BranchStatus status) { this.status = status; }

    public String getBranchPhone() { return branchPhone; }
    public void setBranchPhone(String branchPhone) { this.branchPhone = branchPhone; }

    public String getBranchState() { return branchState; }
    public void setBranchState(String branchState) { this.branchState = branchState; }

    public long getCompanyId() { return companyId; }
    public void setCompanyId(long companyId) { this.companyId = companyId; }
}

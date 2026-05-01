package com.CourierManagement.CourierSystem.Branch;

import java.util.List;
import java.util.stream.Collectors;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import lombok.experimental.SuperBuilder;

@SuperBuilder
public class BranchMapper {

    public static BranchEntity toEntity(BranchReqDto dto, CompanyEntity company) {
        return BranchEntity.builder()
                .branchName(dto.getBranchName())
                .branchCity(dto.getBranchCity())
                .branchState(dto.getBranchState())
                .address(dto.getAddress())
                .branchPhone(dto.getBranchPhone())
                .branchStatus(dto.getStatus())
                .company(company)
                .active(true)       // ✅ updated to active
                .build();
    }

    public static BranchRespDto toDto(BranchEntity branch) {
        return BranchRespDto.builder()
                .branchId(branch.getBranchId())
                .branchName(branch.getBranchName())
                .branchCity(branch.getBranchCity())
                .branchState(branch.getBranchState())
                .address(branch.getAddress())
                .branchPhone(branch.getBranchPhone())
                .status(branch.getBranchStatus())
                .companyId(branch.getCompany().getCompanyId())
                .companyName(branch.getCompany().getCompanyName())
                .createdAt(branch.getDeletedAt()) // optional
                .updatedAt(branch.getDeletedAt()) // optional
                .build();
    }

    public static List<BranchRespDto> toDtoList(List<BranchEntity> branches) {
        return branches.stream()
                .filter(BranchEntity::getActive)  // ✅ filter active
                .map(BranchMapper::toDto)
                .collect(Collectors.toList());
    }

    public static void updateEntity(BranchEntity branch, BranchReqDto reqDto) {
        branch.setBranchName(reqDto.getBranchName());
        branch.setBranchCity(reqDto.getBranchCity());
        branch.setBranchState(reqDto.getBranchState());
        branch.setAddress(reqDto.getAddress());
        branch.setBranchPhone(reqDto.getBranchPhone());
        branch.setBranchStatus(reqDto.getStatus());
    }
}

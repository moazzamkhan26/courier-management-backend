package com.CourierManagement.CourierSystem.Branch;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.CourierManagement.CourierSystem.Company.CompanyRepo;
import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

@Service
public class BranchImpl implements BranchService {

    @Autowired
    private BranchRepo branchRepo;

    @Autowired
    private CompanyRepo companyRepo;

    @Override
    public MessageResponse addBranch(BranchReqDto reqDto) {
        CompanyEntity company = companyRepo.findById(reqDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        BranchEntity entity = BranchMapper.toEntity(reqDto, company);
        entity.setCompanyName(company.getCompanyName());
        branchRepo.save(entity);
        return new MessageResponse("Branch created successfully");
    }

    @Override
    public BranchRespDto getBranchById(Long id) {
        BranchEntity entity = branchRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        return BranchMapper.toDto(entity);   // ✅ DATA RETURN KAR
    }

    @Override
    public List<BranchRespDto> getAllBranches() {
        return branchRepo.findAll()
                .stream()
                .filter(BranchEntity::getActive)   // agar soft delete use kar raha hai
                .map(BranchMapper::toDto)
                .toList();
    }
    @Override
    public MessageResponse updateBranch(long id, BranchReqDto reqDto) {
        BranchEntity branch = branchRepo.findById(id)
                .filter(BranchEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        BranchMapper.updateEntity(branch, reqDto);
        branchRepo.save(branch);
        return new MessageResponse("Branch updated successfully");
    }

    @Override
    public MessageResponse updateBranchStatus(Long id, BranchStatus status) {
        BranchEntity branch = branchRepo.findById(id)
                .filter(BranchEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        branch.setBranchStatus(status);
        branchRepo.save(branch);
        return new MessageResponse("Branch status updated successfully");
    }

    @Override
    public MessageResponse deleteBranch(Long id) {
        BranchEntity branch = branchRepo.findById(id)
                .filter(BranchEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        branch.softDelete();
        branchRepo.save(branch);
        return new MessageResponse("Branch deleted successfully");
    }
}

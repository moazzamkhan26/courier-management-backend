package com.CourierManagement.CourierSystem.Branch;

import java.util.List;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface BranchService {

    MessageResponse addBranch(BranchReqDto reqDto);

     List<BranchRespDto> getAllBranches();

    BranchRespDto getBranchById(Long id);

    MessageResponse updateBranch(long id, BranchReqDto reqDto);

    MessageResponse deleteBranch(Long id);

    MessageResponse updateBranchStatus(Long id, BranchStatus status);
}

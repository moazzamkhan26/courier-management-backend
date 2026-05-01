package com.CourierManagement.CourierSystem.Branch;

import java.time.LocalDateTime;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchRespDto {

    private Long branchId;
    private String branchName;
    private String branchCity;
    private String branchState;
    private String address;
    private String branchPhone;
    private BranchStatus status;

    private Long companyId;
    private String companyName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

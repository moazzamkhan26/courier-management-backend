package com.CourierManagement.CourierSystem.Branch;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface BranchRepo extends JpaRepository<BranchEntity, Long> {
	
	List<BranchEntity> findByActiveTrue();


}

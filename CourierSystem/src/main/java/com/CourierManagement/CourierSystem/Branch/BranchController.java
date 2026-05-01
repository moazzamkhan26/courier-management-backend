package com.CourierManagement.CourierSystem.Branch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    @Autowired
    private BranchService branchService;

   
    @PostMapping("/create")
    public ResponseEntity<MessageResponse> addBranch(@RequestBody BranchReqDto reqDto) {
    	MessageResponse response = branchService.addBranch(reqDto);
        return ResponseEntity.ok(response);
    }


    @GetMapping
    public ResponseEntity<List<BranchRespDto>> getAllBranches() {
    	try {
        List<BranchRespDto> branches = branchService.getAllBranches();
        return ResponseEntity.ok(branches);
    }catch (Exception ex) {
    	return buildErrorResponse(ex);
    }
    	}


    


	private ResponseEntity<List<BranchRespDto>> buildErrorResponse(Exception ex) {
		// TODO Auto-generated method stub
		return null;
	}


	@GetMapping("/{id}")
	public ResponseEntity<?> getBranchById(@PathVariable Long id) {
		BranchRespDto response = branchService.getBranchById(id); //  
	    return ResponseEntity.ok(response);
	}
  @PutMapping("/{id}")
    public ResponseEntity<MessageResponse> updateBranch(
            @PathVariable Long id,
            @RequestBody BranchReqDto reqDto) {
        MessageResponse updated = branchService.updateBranch(id, reqDto);
        return ResponseEntity.ok(updated);
    }

    
    @PatchMapping("/{id}/status")
    public ResponseEntity<MessageResponse> updateBranchStatus(
            @PathVariable Long id,
            @RequestParam BranchStatus status) {
        MessageResponse updated = branchService.updateBranchStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteBranch(@PathVariable Long id) {
        return ResponseEntity.ok(branchService.deleteBranch(id));
    
}
}

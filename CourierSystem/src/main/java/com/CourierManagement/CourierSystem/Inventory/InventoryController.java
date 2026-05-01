package com.CourierManagement.CourierSystem.Inventory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // CREATE
    @PostMapping("/create")
    public ResponseEntity<MessageResponse> addInventory(@RequestBody InventoryReqDto reqDto) {
        MessageResponse response = inventoryService.addInventory(reqDto);
        return ResponseEntity.ok(response);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<InventoryRespDto>> getAllInventories() {
        try {
            List<InventoryRespDto> inventories = inventoryService.getAllInventories();
            return ResponseEntity.ok(inventories);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    private ResponseEntity<List<InventoryRespDto>> buildErrorResponse(Exception ex) {
        return ResponseEntity.badRequest().body(null);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<InventoryRespDto> getInventoryById(@PathVariable Long id) {
        InventoryRespDto inventory = inventoryService.getInventoryById(id);
        return ResponseEntity.ok(inventory);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<MessageResponse> updateInventory(
            @PathVariable Long id,
            @RequestBody InventoryReqDto reqDto) {

        MessageResponse updated = inventoryService.updateInventory(id, reqDto);
        return ResponseEntity.ok(updated);
    }

    // UPDATE STATUS ONLY
    @PatchMapping("/{id}/status")
    public ResponseEntity<MessageResponse> updateInventoryStatus(
            @PathVariable Long id,
            @RequestParam InventoryStatus status) {

        MessageResponse updated = inventoryService.updateInventoryStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteInventory(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.deleteInventory(id));
    }
}

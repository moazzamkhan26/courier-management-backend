package com.CourierManagement.CourierSystem.Shipment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/shipment")
public class ShipmentController {

	@Autowired
	private ShipmentRepo shipmentRepo;

    @Autowired
    private ShipmentService shipmentService;

   

    @PostMapping("/create")
    public ResponseEntity<?> addShipment(@Valid @RequestBody ShipmentReqDto shipmentReqDto) {
        MessageResponse createdShipment = shipmentService.addShipment(shipmentReqDto);
        return ResponseEntity.ok(createdShipment);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("total", shipmentRepo.count());
        stats.put("delivered", shipmentRepo.countByShipmentStatus(ShipmentStatus.DELIVERED));
        stats.put("transit", shipmentRepo.countByShipmentStatus(ShipmentStatus.IN_TRANSIT));

        return ResponseEntity.ok(stats);
    }
    @GetMapping
    public ResponseEntity<?> getAllShipments() {
        try {
            List<ShipmentRespDto> shipments = shipmentService.getAllShipments();
            return ResponseEntity.ok(shipments);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getShipmentById(@PathVariable Long id) {
        try {
            ShipmentRespDto shipment = shipmentService.getShipmentById(id);
            return ResponseEntity.ok(shipment);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }
    
    @GetMapping("/count")
    public Long getTotalShipments() {
        return shipmentRepo.count();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateShipment(@PathVariable Long id,
                                            @Valid @RequestBody ShipmentReqDto shipmentReqDto) {
        try {
            MessageResponse updated = shipmentService.updateShipment(id, shipmentReqDto);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam ShipmentStatus status) {
        try {
            MessageResponse updated = shipmentService.updateShipmentStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteShipment(@PathVariable Long id) {
        try {
            shipmentService.deleteShipment(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Shipment with ID " + id + " deleted successfully!");
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    // Helper method to build error response
    private ResponseEntity<Map<String, String>> buildErrorResponse(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}


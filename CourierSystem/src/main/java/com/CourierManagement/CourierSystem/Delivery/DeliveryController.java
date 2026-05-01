package com.CourierManagement.CourierSystem.Delivery;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @PostMapping("/create")
    public ResponseEntity<?> addDelivery(@Valid @RequestBody DeliveryReqDto reqDto) {
        MessageResponse created = deliveryService.addDelivery(reqDto);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<?> getAllDeliveries() {
        try {
            List<DeliveryRespDto> deliveries = deliveryService.getAllDeliveries();
            return ResponseEntity.ok(deliveries);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDeliveryById(@PathVariable Long id) {
        try {
            DeliveryRespDto delivery = deliveryService.getDeliveryById(id);
            return ResponseEntity.ok(delivery);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateDelivery(@PathVariable Long id,
                                            @Valid @RequestBody DeliveryReqDto reqDto) {
        try {
            MessageResponse updated = deliveryService.updateDelivery(id, reqDto);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateDeliveryStatus(@PathVariable Long id,
                                                  @RequestParam DeliveryStatus status) {
        try {
            MessageResponse updated = deliveryService.updateDeliveryStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDelivery(@PathVariable Long id) {
        try {
            deliveryService.deleteDelivery(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Delivery Attempt with ID " + id + " deleted successfully!");
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    // ---- Helper Method ----
    private ResponseEntity<Map<String, String>> buildErrorResponse(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}

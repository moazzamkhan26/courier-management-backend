package com.CourierManagement.CourierSystem.PricingAndTariff;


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
@RequestMapping("api/Tariff")
public class TariffController {

    @Autowired
    private TariffService tariffService;

    @PostMapping("/create")
    public ResponseEntity<?> addtariff(@Valid @RequestBody TariffReqDto tariffReqDto) {
        MessageResponse createdtariff = tariffService.addTariff(tariffReqDto);
        return ResponseEntity.ok(createdtariff);
    }

    @GetMapping
    public ResponseEntity<?> getAllTariffs() {
        try {
            List<TariffRespDto> tariffs = tariffService.getAllTariffs();
            return ResponseEntity.ok(tariffs);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTariffById(@PathVariable Long id) {
        try {
            TariffRespDto tariff = tariffService.getTariffById(id);
            return ResponseEntity.ok(tariff);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTariff(@PathVariable Long id,
                                            @Valid @RequestBody TariffReqDto tariffReqDto) {
        try {
            MessageResponse updated = tariffService.updateTariff(id, tariffReqDto);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam TariffStatus status) {
        try {
            MessageResponse updated = tariffService.updateTariffStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return buildErrorResponse(ex);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTariff(@PathVariable Long id) {
        try {
            tariffService.deleteTariff(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Tariff with ID " + id + " deleted successfully!");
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


package com.CourierManagement.CourierSystem.TrackingHistory;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    @Autowired
    private TrackingService trackingService;

    // ✅ ADD TRACKING
    @PostMapping
    public ResponseEntity<MessageResponse> addTracking(@RequestBody TrackingReqDto dto) {

        MessageResponse response = trackingService.addTracking(
                dto.getShipmentId(),
                dto.getStatus(),
                dto.getLocation(),
                dto.getRemarks()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ GET FULL TRACKING HISTORY
    @GetMapping("/{shipmentId}")
    public ResponseEntity<List<TrackingRespDto>> getTrackingById(@PathVariable Long shipmentId) {

        List<TrackingRespDto> trackingList =
                trackingService.getTrackingByShipmentId(shipmentId);

        return ResponseEntity.ok(trackingList);
    }

    // ✅ GET LATEST STATUS
    @GetMapping("/{shipmentId}/latest")
    public ResponseEntity<TrackingRespDto> getLatestTracking(@PathVariable Long shipmentId) {

        TrackingRespDto response =
                trackingService.getLatestTracking(shipmentId);

        return ResponseEntity.ok(response);
    }
}
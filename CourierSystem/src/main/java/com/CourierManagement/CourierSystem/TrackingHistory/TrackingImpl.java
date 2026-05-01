package com.CourierManagement.CourierSystem.TrackingHistory;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.Shipment.ShipmentEntity;
import com.CourierManagement.CourierSystem.Shipment.ShipmentRepo;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

@Service
public class TrackingImpl implements TrackingService {

    @Autowired
    private TrackingRepo trackingRepo;

    @Autowired
    private ShipmentRepo shipmentRepo;

    @Autowired
    private TrackingMapper mapper;   // ✅ ADD THIS

    // ✅ ADD TRACKING
    @Override
    public MessageResponse addTracking(Long shipmentId, TrackingStatus status, String location, String remarks) {

        ShipmentEntity shipment = shipmentRepo.findById(shipmentId)
                .orElseThrow(() -> new RuntimeException("Shipment not found"));

        TrackingEntity tracking = TrackingEntity.builder()
                .shipment(shipment)
                .status(status)
                .location(location)
                .timestamp(LocalDateTime.now())
                .remarks(remarks)
                .build();

      
        trackingRepo.save(tracking);
        return new MessageResponse("tracking history created successfully");
       
    }

    // ✅ GET ALL TRACKING (TIMELINE)
    @Override
    public List<TrackingRespDto> getTrackingByShipmentId(Long shipmentId) {

        return trackingRepo
                .findByShipment_ShipmentIdOrderByTimestampAsc(shipmentId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    // ✅ GET LATEST STATUS
    @Override
    public TrackingRespDto getLatestTracking(Long shipmentId) {

        TrackingEntity entity = trackingRepo
                .findTopByShipment_ShipmentIdOrderByTimestampDesc(shipmentId)
                .orElseThrow(() -> new RuntimeException("Tracking not found"));

        return mapper.toDto(entity);
    }
}
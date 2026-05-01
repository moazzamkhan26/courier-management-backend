package com.CourierManagement.CourierSystem.TrackingHistory;

import java.util.List;
import java.util.Optional;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface TrackingService {

    // ✅ RETURN DTO
    MessageResponse addTracking(Long shipmentId, TrackingStatus status, String location, String remarks);

    // ✅ RETURN DTO LIST
    List<TrackingRespDto> getTrackingByShipmentId(Long shipmentId);

    // ✅ ADD THIS (missing)
    TrackingRespDto getLatestTracking(Long shipmentId);
  }
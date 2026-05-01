package com.CourierManagement.CourierSystem.TrackingHistory;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CourierManagement.CourierSystem.Shipment.ShipmentEntity;

public interface TrackingRepo extends JpaRepository<TrackingEntity, Long>{

    // Get all tracking records of a shipment
    List<TrackingEntity> findByShipment_ShipmentIdOrderByTimestampAsc(Long shipmentId);

	Optional<TrackingEntity> findTopByShipment_ShipmentIdOrderByTimestampDesc(Long shipmentId);
}

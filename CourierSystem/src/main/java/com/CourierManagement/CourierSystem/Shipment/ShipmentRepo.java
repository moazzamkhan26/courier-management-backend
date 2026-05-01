package com.CourierManagement.CourierSystem.Shipment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
	public interface ShipmentRepo extends JpaRepository<ShipmentEntity, Long> {
	long countByShipmentStatus(ShipmentStatus status);
	}
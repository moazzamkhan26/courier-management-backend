package com.CourierManagement.CourierSystem.Delivery;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepo extends JpaRepository<DeliveryEntity, Long> {
	List<DeliveryEntity> findByActiveTrue();
}

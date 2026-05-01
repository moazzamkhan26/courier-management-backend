package com.CourierManagement.CourierSystem.Inventory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface InventoryRepo extends JpaRepository<InventoryEntity, Long> {
	List<InventoryEntity> findByActiveTrue();
}

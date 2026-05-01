package com.CourierManagement.CourierSystem.Customer;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<CustomerEntity, Long> {
	List<CustomerEntity> findByActiveTrue();
}

package com.CourierManagement.CourierSystem.PricingAndTariff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TariffRepo extends JpaRepository<TariffEntity, Long> {
}
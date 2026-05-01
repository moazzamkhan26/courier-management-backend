package com.CourierManagement.CourierSystem.PricingAndTariff;

public enum TariffStatus {
    ACTIVE,        // Tariff is currently in use
    INACTIVE,      // Tariff exists but not used
    EXPIRED,       // Tariff validity is over
    DRAFT          // Tariff created but not published/live
}

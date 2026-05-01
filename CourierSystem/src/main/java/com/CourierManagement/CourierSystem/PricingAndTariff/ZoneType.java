package com.CourierManagement.CourierSystem.PricingAndTariff;

public enum ZoneType {
    LOCAL,          // Same city
    REGIONAL,       // Same state or neighbouring state
    NATIONAL,       // Anywhere inside country
    INTERNATIONAL,  // Outside country
    
    ZONE_A,         // Custom zone A (Metro cities etc.)
    ZONE_B,         // Custom zone B
    ZONE_C          // Custom zone C
}

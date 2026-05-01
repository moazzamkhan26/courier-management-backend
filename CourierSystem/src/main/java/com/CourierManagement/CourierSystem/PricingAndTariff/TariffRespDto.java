package com.CourierManagement.CourierSystem.PricingAndTariff;

import java.time.LocalDate;

import com.CourierManagement.CourierSystem.Shipment.ShipmentType;

public class TariffRespDto {

    public Long tariffId;
    public String tariffName;
    public String description;

    public ShipmentType shipmentType;

    public Double weightFrom;
    public Double weightTo;
    public Double baseWeight;

    public Double basePrice;
    public Double pricePerKg;
    public Double pricePerKm;
    public Double fixedCharge;
    public Double fuelChargePercentage;
    public Double taxPercentage;
    public Double discountPercentage;

    public String originCity;
    public String destinationCity;
    public ZoneType zoneType;

    public Long companyId;
    public String companyName;

    public Long branchId;
    public String branchName;

    public TariffStatus status;

    public LocalDate effectiveFrom;
    public LocalDate effectiveTo;
}

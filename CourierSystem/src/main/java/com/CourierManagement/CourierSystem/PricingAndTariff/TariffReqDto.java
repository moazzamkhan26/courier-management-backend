package com.CourierManagement.CourierSystem.PricingAndTariff;

import com.CourierManagement.CourierSystem.Shipment.ShipmentType;
import jakarta.validation.constraints.*;

public record TariffReqDto(

    @NotNull(message = "Tariff name is required")
    @Size(max = 100)
    String tariffName,

    @Size(max = 500)
    String description,

    @NotNull(message = "Shipment type is required")
    ShipmentType shipmentType,

    @NotNull(message = "Weight from is required")
    @PositiveOrZero(message = "Weight from must be zero or positive")
    Double weightFrom,

    @NotNull(message = "Weight to is required")
    @Positive(message = "Weight to must be positive")
    Double weightTo,

    @PositiveOrZero(message = "Base weight must be zero or positive")
    Double baseWeight,

    @PositiveOrZero(message = "Base price must be zero or positive")
    Double basePrice,

    @PositiveOrZero(message = "Price per kg must be zero or positive")
    Double pricePerKg,

    @PositiveOrZero(message = "Price per km must be zero or positive")
    Double pricePerKm,

    @PositiveOrZero(message = "Fixed charge must be zero or positive")
    Double fixedCharge,

    @PositiveOrZero(message = "Fuel charge percentage must be zero or positive")
    Double fuelChargePercentage,

    @PositiveOrZero(message = "Tax percentage must be zero or positive")
    Double taxPercentage,

    @PositiveOrZero(message = "Discount percentage must be zero or positive")
    Double discountPercentage,

    @Size(max = 100)
    String originCity,

    @Size(max = 100)
    String destinationCity,

    @NotNull(message = "Company ID is required")
    Long companyId

) {}

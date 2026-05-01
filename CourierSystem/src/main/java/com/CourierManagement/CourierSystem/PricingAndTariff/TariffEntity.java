package com.CourierManagement.CourierSystem.PricingAndTariff;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Shipment.ShipmentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tariff",
        uniqueConstraints = { @UniqueConstraint(columnNames = {"company_id", "tariff_name"})   }
)
public class TariffEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tariff_id")
    private Long tariffId;

    @Column(name = "tariff_name", nullable = false)
    private String tariffName;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "shipment_type", nullable = false)
    private ShipmentType shipmentType;

    @Column(name = "weight_from", nullable = false)
    private Double weightFrom;

    @Column(name = "weight_to", nullable = false)
    private Double weightTo;

    @Column(name = "base_weight")
    private Double baseWeight;

    @Column(name = "base_price")
    private Double basePrice;

    @Column(name = "price_per_kg")
    private Double pricePerKg;

    @Column(name = "price_per_km")
    private Double pricePerKm;

    @Column(name = "fixed_charge")
    private Double fixedCharge;

    @Column(name = "fuel_charge_percentage")
    private Double fuelChargePercentage;

    @Column(name = "tax_percentage")
    private Double taxPercentage;

    @Column(name = "discount_percentage")
    private Double discountPercentage;

    @Column(name = "origin_city")
    private String originCity;

    @Column(name = "destination_city")
    private String destinationCity;

    @Enumerated(EnumType.STRING)
    @Column(name = "zone_type")
    private ZoneType zoneType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private BranchEntity branch;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TariffStatus status;

    @Column(name = "effective_from")
    private LocalDate effectiveFrom;

    @Column(name = "effective_to")
    private LocalDate effectiveTo;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_deleted")
    private Boolean isDeleted;
}

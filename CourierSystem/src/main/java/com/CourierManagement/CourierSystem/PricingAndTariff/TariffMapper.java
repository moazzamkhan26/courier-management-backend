package com.CourierManagement.CourierSystem.PricingAndTariff;

import org.springframework.stereotype.Component;

@Component
public class TariffMapper {

    // Convert ReqDto → Entity
    public TariffEntity toEntity(TariffReqDto dto) {
        TariffEntity entity = new TariffEntity();
        entity.setTariffName(dto.tariffName());
        entity.setShipmentType(dto.shipmentType());
        entity.setWeightFrom(dto.weightFrom());
        entity.setWeightTo(dto.weightTo());
        entity.setBaseWeight(dto.baseWeight());
        entity.setBasePrice(dto.basePrice());
        entity.setPricePerKg(dto.pricePerKg());
        entity.setPricePerKm(dto.pricePerKm());
        entity.setFixedCharge(dto.fixedCharge());
        entity.setFuelChargePercentage(dto.fuelChargePercentage());
        entity.setTaxPercentage(dto.taxPercentage());
        entity.setDiscountPercentage(dto.discountPercentage());
        entity.setOriginCity(dto.originCity());
        entity.setDestinationCity(dto.destinationCity());
        return entity;
    }

    // Convert Entity → RespDto
    public TariffRespDto toDto(TariffEntity entity) {
        TariffRespDto dto = new TariffRespDto();
        dto.tariffId = entity.getTariffId();
        dto.tariffName = entity.getTariffName();
        dto.description = entity.getDescription();
        dto.shipmentType = entity.getShipmentType();
        dto.weightFrom = entity.getWeightFrom();
        dto.weightTo = entity.getWeightTo();
        dto.baseWeight = entity.getBaseWeight();
        dto.basePrice = entity.getBasePrice();
        dto.pricePerKg = entity.getPricePerKg();
        dto.pricePerKm = entity.getPricePerKm();
        dto.fixedCharge = entity.getFixedCharge();
        dto.fuelChargePercentage = entity.getFuelChargePercentage();
        dto.taxPercentage = entity.getTaxPercentage();
        dto.discountPercentage = entity.getDiscountPercentage();
        dto.originCity = entity.getOriginCity();
        dto.destinationCity = entity.getDestinationCity();
        dto.zoneType = entity.getZoneType();

        if (entity.getCompany() != null) {
            dto.companyId = entity.getCompany().getCompanyId();
            dto.companyName = entity.getCompany().getCompanyName();
        }

        if (entity.getBranch() != null) {
            dto.branchId = entity.getBranch().getBranchId();
            dto.branchName = entity.getBranch().getBranchName();
        }

        dto.status = entity.getStatus();
        dto.effectiveFrom = entity.getEffectiveFrom();
        dto.effectiveTo = entity.getEffectiveTo();
        return dto;
    }

    // Update existing entity from ReqDto
    public void updateEntityFromDto(TariffReqDto dto, TariffEntity entity) {
        entity.setTariffName(dto.tariffName());
        entity.setShipmentType(dto.shipmentType());
        entity.setWeightFrom(dto.weightFrom());
        entity.setWeightTo(dto.weightTo());
        entity.setBaseWeight(dto.baseWeight());
        entity.setBasePrice(dto.basePrice());
        entity.setPricePerKg(dto.pricePerKg());
        entity.setPricePerKm(dto.pricePerKm());
        entity.setFixedCharge(dto.fixedCharge());
        entity.setFuelChargePercentage(dto.fuelChargePercentage());
        entity.setTaxPercentage(dto.taxPercentage());
        entity.setDiscountPercentage(dto.discountPercentage());
        entity.setOriginCity(dto.originCity());
        entity.setDestinationCity(dto.destinationCity());
         }
}

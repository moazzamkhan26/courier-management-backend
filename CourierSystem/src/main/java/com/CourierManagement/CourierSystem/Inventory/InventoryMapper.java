package com.CourierManagement.CourierSystem.Inventory;

import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {

    public InventoryEntity toEntity(InventoryReqDto dto) {
        if (dto == null) return null;

        return InventoryEntity.builder()
                .itemName(dto.getItemName())
                .itemCode(dto.getItemCode())
                .category(dto.getCategory())
                .description(dto.getDescription())
                .quantity(dto.getQuantity())
                .minimumStock(dto.getMinimumStock())
                .maximumStock(dto.getMaximumStock())
                .unit(dto.getUnit())
                .purchasePrice(dto.getPurchasePrice())
                .sellingPrice(dto.getSellingPrice())
                .discount(dto.getDiscount())
                .supplierId(dto.getSupplierId())
                .supplierName(dto.getSupplierName())
                .purchaseDate(dto.getPurchaseDate())
                .expiryDate(dto.getExpiryDate())
                .warehouseLocation(dto.getWarehouseLocation())
                .rackNumber(dto.getRackNumber())
                .build();
    }

    public InventoryRespDto toRespDto(InventoryEntity entity) {
        if (entity == null) return null;

        return InventoryRespDto.builder()
                .id(entity.getId())
                .itemName(entity.getItemName())
                .itemCode(entity.getItemCode())
                .category(entity.getCategory())
                .description(entity.getDescription())
                .quantity(entity.getQuantity())
                .minimumStock(entity.getMinimumStock())
                .maximumStock(entity.getMaximumStock())
                .unit(entity.getUnit())
                .purchasePrice(entity.getPurchasePrice())
                .sellingPrice(entity.getSellingPrice())
                .discount(entity.getDiscount())
                .supplierId(entity.getSupplierId())
                .supplierName(entity.getSupplierName())
                .purchaseDate(entity.getPurchaseDate())
                .expiryDate(entity.getExpiryDate())
                .warehouseLocation(entity.getWarehouseLocation())
                .rackNumber(entity.getRackNumber())
                .active(entity.getActive())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntityFromDto(InventoryReqDto dto, InventoryEntity entity) {
        if (dto == null || entity == null) return;

        entity.setItemName(dto.getItemName());
        entity.setItemCode(dto.getItemCode());
        entity.setCategory(dto.getCategory());
        entity.setDescription(dto.getDescription());
        entity.setQuantity(dto.getQuantity());
        entity.setMinimumStock(dto.getMinimumStock());
        entity.setMaximumStock(dto.getMaximumStock());
        entity.setUnit(dto.getUnit());
        entity.setPurchasePrice(dto.getPurchasePrice());
        entity.setSellingPrice(dto.getSellingPrice());
        entity.setDiscount(dto.getDiscount());
        entity.setSupplierId(dto.getSupplierId());
        entity.setSupplierName(dto.getSupplierName());
        entity.setPurchaseDate(dto.getPurchaseDate());
        entity.setExpiryDate(dto.getExpiryDate());
        entity.setWarehouseLocation(dto.getWarehouseLocation());
        entity.setRackNumber(dto.getRackNumber());
        }
}

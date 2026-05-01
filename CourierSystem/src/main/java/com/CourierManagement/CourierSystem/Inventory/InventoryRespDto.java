package com.CourierManagement.CourierSystem.Inventory;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryRespDto {

    private Long id;
    private String itemName;
    private String itemCode;
    private InventoryCategory category;
    private String description;
    private Integer quantity;
    private Integer minimumStock;
    private Integer maximumStock;
    private String unit;
    private Double purchasePrice;
    private Double sellingPrice;
    private Double discount;
    private Long supplierId;
    private String supplierName;
    private java.time.LocalDate purchaseDate;
    private java.time.LocalDate expiryDate;
    private String warehouseLocation;
    private String rackNumber;
    private Boolean active;
    private InventoryStatus status;
    private java.time.LocalDateTime createdAt;
    private java.time.LocalDateTime updatedAt;
}

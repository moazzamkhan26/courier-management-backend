package com.CourierManagement.CourierSystem.Inventory;

import java.time.LocalDate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReqDto {

    @NotBlank(message = "Item name is required")
    @Size(max = 100, message = "Item name must be at most 100 characters")
    private String itemName;

    @NotBlank(message = "Item code is required")
    @Size(max = 50, message = "Item code must be at most 50 characters")
    @Pattern(regexp = "^[A-Za-z0-9_-]+$", message = "Item code can contain letters, numbers, _ and - only")
    private String itemCode;

    @NotNull(message = "Category is required")
    private InventoryCategory category;

    @Size(max = 255, message = "Description can be at most 255 characters")
    private String description;

    @NotNull(message = "Quantity is required")
    @PositiveOrZero(message = "Quantity must be zero or positive")
    private Integer quantity;

    @NotNull(message = "Minimum stock is required")
    @PositiveOrZero(message = "Minimum stock must be zero or positive")
    private Integer minimumStock;

    @NotNull(message = "Maximum stock is required")
    @PositiveOrZero(message = "Maximum stock must be zero or positive")
    private Integer maximumStock;

    @NotBlank(message = "Unit is required")
    @Size(max = 20, message = "Unit must be at most 20 characters")
    private String unit;

    @NotNull(message = "Purchase price is required")
    @PositiveOrZero(message = "Purchase price must be zero or positive")
    private Double purchasePrice;

    @NotNull(message = "Selling price is required")
    @PositiveOrZero(message = "Selling price must be zero or positive")
    private Double sellingPrice;

    @PositiveOrZero(message = "Discount must be zero or positive")
    private Double discount;

    @NotNull(message = "Supplier ID is required")
    private Long supplierId;

    @NotBlank(message = "Supplier name is required")
    @Size(max = 100, message = "Supplier name must be at most 100 characters")
    private String supplierName;

    @NotNull(message = "Purchase date is required")
    private LocalDate purchaseDate;

    private LocalDate expiryDate;

    @NotBlank(message = "Warehouse location is required")
    @Size(max = 100, message = "Warehouse location must be at most 100 characters")
    private String warehouseLocation;

    @NotBlank(message = "Rack number is required")
    @Size(max = 50, message = "Rack number must be at most 50 characters")
    private String rackNumber;
    
}

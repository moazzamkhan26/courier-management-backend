package com.CourierManagement.CourierSystem.Shipment;

import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentReqDto {

    @NotBlank(message = "Sender name cannot be blank")
    @Size(max = 100, message = "Sender name cannot exceed 100 characters")
    private String senderName;

    @NotBlank(message = "Sender address cannot be blank")
    @Size(max = 200, message = "Sender address cannot exceed 200 characters")
    private String senderAddress;

    @NotBlank(message = "Sender phone cannot be blank")
    @Size(max = 15, message = "Sender phone cannot exceed 15 characters")
    private String senderPhone;

    @NotBlank(message = "Receiver name cannot be blank")
    @Size(max = 100, message = "Receiver name cannot exceed 100 characters")
    private String receiverName;

    @NotBlank(message = "Receiver address cannot be blank")
    @Size(max = 200, message = "Receiver address cannot exceed 200 characters")
    private String receiverAddress;

    @NotBlank(message = "Receiver phone cannot be blank")
    @Size(max = 15, message = "Receiver phone cannot exceed 15 characters")
    private String receiverPhone;

    @NotNull(message = "Shipment date cannot be null")
    private LocalDate shipmentDate;

    @NotNull(message = "Shipment time cannot be null")
    private LocalTime shipmentTime;

    @NotNull(message = "Shipment type cannot be null")
    private ShipmentType shipmentType;

    @NotNull(message = "Shipment quantity cannot be null")
    @Min(value = 1, message = "Shipment quantity must be at least 1")
    private Integer shipmentQuantity;

    @NotNull(message = "Package weight cannot be null")
    @DecimalMin(value = "0.1", message = "Package weight must be greater than 0")
    private Double packageWeight;
}

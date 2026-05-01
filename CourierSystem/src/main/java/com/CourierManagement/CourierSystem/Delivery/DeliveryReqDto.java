package com.CourierManagement.CourierSystem.Delivery;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record DeliveryReqDto(

        @NotNull(message = "Shipment ID is required")
        Long shipmentId,

        @NotNull(message = "Attempt date & time is required")
        LocalDateTime attemptDateTime,

        @NotNull(message = "Attempted by (Employee ID) is required")
        Long attemptedBy,

        @NotNull(message = "Delivery status is required")
        DeliveryStatus deliveryStatus,

        DeliveryType deliveryType,

        @Size(max = 500, message = "Remarks must be up to 500 characters")
        String remarks,

        @Size(max = 100, message = "Reason code must be up to 100 characters")
        String reasonCode,

        LocalDateTime nextAttemptDateTime,

        @Size(max = 200, message = "Location must be up to 200 characters")
        String location,

        @Size(max = 100, message = "Receiver name must be up to 100 characters")
        String receiverName,

        @Size(max = 200, message = "Receiver signature URL must be up to 200 characters")
        String receiverSignatureUrl,

        @Size(max = 200, message = "Proof of delivery URL must be up to 200 characters")
        String proofOfDeliveryUrl,

        @Size(max = 20, message = "Contact attempted number must be up to 20 characters")
        String contactAttemptedNumber,

        Boolean isRescheduled,

        @Size(max = 200, message = "Reschedule reason must be up to 200 characters")
        String rescheduleReason
) {}
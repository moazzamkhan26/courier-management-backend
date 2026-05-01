package com.CourierManagement.CourierSystem.Delivery;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryRespDto {
	
    private Long id;
    private Long shipmentId;
    private LocalDateTime attemptDateTime;
    private Long attemptedBy;
    private DeliveryStatus deliveryStatus;
    private DeliveryType deliveryType;
    private String remarks;
    private String reasonCode;
    private LocalDateTime nextAttemptDateTime;
    private String location;
    private String receiverName;
    private String receiverSignatureUrl;
    private Integer deliveredQuantity;
    private Integer undeliveredQuantity;
    private String proofOfDeliveryUrl;
    private String contactAttemptedNumber;
    private Boolean isRescheduled;
    private String rescheduleReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

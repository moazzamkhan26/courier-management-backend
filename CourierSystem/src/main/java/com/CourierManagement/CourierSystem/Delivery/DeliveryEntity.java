package com.CourierManagement.CourierSystem.Delivery;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;


@Entity
@Table(name = "delivery_attempts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryEntity extends BaseEntity{

	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "shipment_id", nullable = false)
    private Long shipmentId;

    @Column(name = "attempt_date_time", nullable = false)
    private LocalDateTime attemptDateTime;

    @Column(name = "attempted_by", nullable = false)
    private Long attemptedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_status", nullable = false, length = 20)
    private DeliveryStatus deliveryStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_type", length = 20)
    private DeliveryType deliveryType;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @Column(name = "reason_code", length = 100)
    private String reasonCode;

    @Column(name = "next_attempt_date_time")
    private LocalDateTime nextAttemptDateTime;

    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "receiver_name", length = 100)
    private String receiverName;

    @Column(name = "receiver_signature_url", length = 200)
    private String receiverSignatureUrl;

    @Column(name = "delivered_quantity")
    private Integer deliveredQuantity;

    @Column(name = "undelivered_quantity")
    private Integer undeliveredQuantity;
    
    
    @Column(name = "proof_of_delivery_url", length = 200)
    private String proofOfDeliveryUrl;

    @Column(name = "contact_attempted_number", length = 20)
    private String contactAttemptedNumber;

    @Column(name = "is_rescheduled")
    private Boolean isRescheduled;

    @Column(name = "reschedule_reason", length = 200)
    private String rescheduleReason;
    
   
   
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

package com.CourierManagement.CourierSystem.TrackingHistory;

import java.time.LocalDateTime;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Shipment.ShipmentEntity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tracking_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id", nullable = false)
    private ShipmentEntity shipment;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TrackingStatus status;

    @Column(name = "location", length = 150)
    private String location;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "remarks", length = 250)
    private String remarks;
}
package com.CourierManagement.CourierSystem.TrackingHistory;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TrackingRespDto {

    private Long id;
    private Long shipmentId;
    private TrackingStatus status;
    private String location;
    private LocalDateTime timestamp;
    private String remarks;
}
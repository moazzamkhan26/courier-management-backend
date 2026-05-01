package com.CourierManagement.CourierSystem.TrackingHistory;

import lombok.Data;

@Data
public class TrackingReqDto {

    private Long shipmentId;
    private TrackingStatus status;
    private String location;
    private String remarks;
}
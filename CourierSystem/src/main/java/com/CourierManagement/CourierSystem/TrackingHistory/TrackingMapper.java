package com.CourierManagement.CourierSystem.TrackingHistory;

import org.springframework.stereotype.Component;

@Component
public class TrackingMapper {

    public TrackingRespDto toDto(TrackingEntity entity) {
        return TrackingRespDto.builder()
                .id(entity.getId())
                .shipmentId(entity.getShipment().getShipmentId())
                .status(entity.getStatus())
                .location(entity.getLocation())
                .timestamp(entity.getTimestamp())
                .remarks(entity.getRemarks())
                .build();
    }
}
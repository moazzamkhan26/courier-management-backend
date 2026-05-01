package com.CourierManagement.CourierSystem.Shipment;

import org.springframework.stereotype.Component;

@Component
public class ShipmentMapper {

    // Convert Request DTO → Entity
    public ShipmentEntity toEntity(ShipmentReqDto dto) {
        ShipmentEntity shipment = new ShipmentEntity();
        shipment.setSenderName(dto.getSenderName());
        shipment.setSenderAddress(dto.getSenderAddress());
        shipment.setSenderPhone(dto.getSenderPhone());
        shipment.setReceiverName(dto.getReceiverName());
        shipment.setReceiverAddress(dto.getReceiverAddress());
        shipment.setReceiverPhone(dto.getReceiverPhone());
        shipment.setShipmentDate(dto.getShipmentDate());
        shipment.setShipmentTime(dto.getShipmentTime());
        shipment.setShipmentType(dto.getShipmentType());
        shipment.setShipmentQuantity(dto.getShipmentQuantity());
        shipment.setPackageWeight(dto.getPackageWeight());
        return shipment;
    }

    // Convert Entity → Response DTO
    public ShipmentRespDto toDto(ShipmentEntity entity) {
        return new ShipmentRespDto(
                entity.getShipmentId(),
                entity.getSenderName(),
                entity.getSenderAddress(),
                entity.getSenderPhone(),
                entity.getReceiverName(),
                entity.getReceiverAddress(),
                entity.getReceiverPhone(),
                entity.getShipmentDate(),
                entity.getShipmentTime(),
                entity.getShipmentStatus(),
                entity.getShipmentType(),
                entity.getShipmentQuantity(),
                entity.getPackageWeight(),
                entity.getTrackingNumber()
        );
    }
      
    public void updateEntity(ShipmentEntity entity, ShipmentReqDto dto) {
        entity.setSenderName(dto.getSenderName());
        entity.setSenderAddress(dto.getSenderAddress());
        entity.setSenderPhone(dto.getSenderPhone());
        entity.setReceiverName(dto.getReceiverName());
        entity.setReceiverAddress(dto.getReceiverAddress());
        entity.setReceiverPhone(dto.getReceiverPhone());
        entity.setShipmentDate(dto.getShipmentDate());
        entity.setShipmentTime(dto.getShipmentTime());
        entity.setShipmentType(dto.getShipmentType());
        entity.setShipmentQuantity(dto.getShipmentQuantity());
        entity.setPackageWeight(dto.getPackageWeight());
    }
}

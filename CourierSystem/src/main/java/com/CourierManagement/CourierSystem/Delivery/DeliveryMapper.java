package com.CourierManagement.CourierSystem.Delivery;

import org.springframework.stereotype.Component;

@Component
public class DeliveryMapper {

    // -------- ReqDto → Entity --------
    public DeliveryEntity toEntity(DeliveryReqDto dto) {

        return DeliveryEntity.builder()
                .shipmentId(dto.shipmentId())
                .attemptDateTime(dto.attemptDateTime())
                .attemptedBy(dto.attemptedBy())
                .deliveryStatus(dto.deliveryStatus())
                .deliveryType(dto.deliveryType())
                .remarks(dto.remarks())
                .reasonCode(dto.reasonCode())
                .nextAttemptDateTime(dto.nextAttemptDateTime())
                .location(dto.location())
                .receiverName(dto.receiverName())
                .receiverSignatureUrl(dto.receiverSignatureUrl())
                .proofOfDeliveryUrl(dto.proofOfDeliveryUrl())
                .contactAttemptedNumber(dto.contactAttemptedNumber())
                .isRescheduled(dto.isRescheduled())
                .rescheduleReason(dto.rescheduleReason())
                .build();
    }
    
    

    // -------- Entity → RespDto --------
    public DeliveryRespDto toRespDto(DeliveryEntity entity) {

        return new DeliveryRespDto(
                entity.getId(),
                entity.getShipmentId(),
                entity.getAttemptDateTime(),
                entity.getAttemptedBy(),
                entity.getDeliveryStatus(),
                entity.getDeliveryType(),
                entity.getRemarks(),
                entity.getReasonCode(),
                entity.getNextAttemptDateTime(),
                entity.getLocation(),
                entity.getReceiverName(),
                entity.getReceiverSignatureUrl(),
                entity.getDeliveredQuantity(),
                entity.getUndeliveredQuantity(),
                entity.getProofOfDeliveryUrl(),
                entity.getContactAttemptedNumber(),
                entity.getIsRescheduled(),
                entity.getRescheduleReason(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    // -------- Update existing entity --------
    public void updateEntityFromDto(DeliveryReqDto dto, DeliveryEntity entity) {

        entity.setShipmentId(dto.shipmentId());
        entity.setAttemptDateTime(dto.attemptDateTime());
        entity.setAttemptedBy(dto.attemptedBy());
        entity.setDeliveryStatus(dto.deliveryStatus());
        entity.setDeliveryType(dto.deliveryType());
        entity.setRemarks(dto.remarks());
        entity.setReasonCode(dto.reasonCode());
        entity.setNextAttemptDateTime(dto.nextAttemptDateTime());
        entity.setLocation(dto.location());
        entity.setReceiverName(dto.receiverName());
        entity.setReceiverSignatureUrl(dto.receiverSignatureUrl());
        entity.setProofOfDeliveryUrl(dto.proofOfDeliveryUrl());
        entity.setContactAttemptedNumber(dto.contactAttemptedNumber());
        entity.setIsRescheduled(dto.isRescheduled());
        entity.setRescheduleReason(dto.rescheduleReason());
    }
}

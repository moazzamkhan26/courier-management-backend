package com.CourierManagement.CourierSystem.Delivery;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.Shipment.ShipmentEntity;
import com.CourierManagement.CourierSystem.Shipment.ShipmentRepo;
import com.CourierManagement.CourierSystem.Shipment.ShipmentStatus;
import com.CourierManagement.CourierSystem.TrackingHistory.TrackingService;
import com.CourierManagement.CourierSystem.TrackingHistory.TrackingStatus;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

@Service
public class DeliveryImpl implements DeliveryService {

    @Autowired
    private DeliveryRepo deliveryRepo;

    @Autowired
    private DeliveryMapper mapper;
    
    @Autowired
    private ShipmentRepo shipmentRepo;

    @Autowired
    private TrackingService trackingService;

    @Override
    public MessageResponse addDelivery(DeliveryReqDto dto) {

        DeliveryEntity delivery = mapper.toEntity(dto);

        // ✅ Save delivery
        DeliveryEntity saved = deliveryRepo.save(delivery);

        // 🔥 Get shipment
        ShipmentEntity shipment = shipmentRepo.findById(
                dto.shipmentId()   // or dto.shipmentId() if record
        ).orElseThrow(() -> new RuntimeException("Shipment not found"));

        // 🔥 If delivered
        if (saved.getDeliveryStatus() == DeliveryStatus.DELIVERED) {

            // ✅ Update shipment
            shipment.setShipmentStatus(ShipmentStatus.DELIVERED);
            shipmentRepo.save(shipment);

            // ✅ Add tracking
            trackingService.addTracking(
                    shipment.getShipmentId(),
                    TrackingStatus.DELIVERED,
                    "Customer Location",
                    "Shipment delivered successfully"
            );
        }

        // ✅ Return proper response
        return new MessageResponse("Delivery added successfully");
    }
    
    @Override
    public List<DeliveryRespDto> getAllDeliveries() {
        return deliveryRepo.findAll()
                .stream()
                .filter(d -> Boolean.TRUE.equals(d.getActive()))   // SOFT DELETE FILTER
                .map(mapper::toRespDto)
                .toList();
    }

    @Override
    public DeliveryRespDto getDeliveryById(Long id) {
        DeliveryEntity entity = deliveryRepo.findById(id)
                .filter(DeliveryEntity::getActive)  // SOFT DELETE FILTER
                .orElseThrow(() -> new RuntimeException("Delivery attempt not found"));
        return mapper.toRespDto(entity);
    }

    @Override
    public MessageResponse deleteDelivery(Long id) {
        DeliveryEntity entity = deliveryRepo.findById(id)
                .filter(DeliveryEntity::getActive)  // SOFT DELETE FILTER
                .orElseThrow(() -> new RuntimeException("Delivery attempt not found"));

        entity.softDelete();     // SOFT DELETE (BaseEntity method)
        deliveryRepo.save(entity);

        return new MessageResponse("Delivery attempt deleted successfully");
    }

    @Override
    public MessageResponse updateDelivery(Long id, DeliveryReqDto reqDto) {
        DeliveryEntity entity = deliveryRepo.findById(id)
                .filter(DeliveryEntity::getActive)  // SOFT DELETE FILTER
                .orElseThrow(() -> new RuntimeException("Delivery attempt not found"));

        mapper.updateEntityFromDto(reqDto, entity);
        deliveryRepo.save(entity);

        return new MessageResponse("Delivery attempt updated successfully");
    }

    @Override
    public MessageResponse updateDeliveryStatus(Long id, DeliveryStatus status) {
        DeliveryEntity entity = deliveryRepo.findById(id)
                .filter(DeliveryEntity::getActive)  // SOFT DELETE FILTER
                .orElseThrow(() -> new RuntimeException("Delivery attempt not found"));

        entity.setDeliveryStatus(status);
        deliveryRepo.save(entity);

        return new MessageResponse("Delivery status updated successfully");
    }
}

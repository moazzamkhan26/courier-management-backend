package com.CourierManagement.CourierSystem.Shipment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.TrackingHistory.TrackingService;
import com.CourierManagement.CourierSystem.payload.MessageResponse;
import jakarta.validation.Valid;

import java.util.List;

@Service
public class ShipmentImpl implements ShipmentService {

    @Autowired
    private ShipmentRepo shipmentRepo;

    @Autowired
    private ShipmentMapper mapper;
    
    @Autowired
    private TrackingService trackingService;

    @Override
    public MessageResponse addShipment(@Valid ShipmentReqDto reqDto) {
        ShipmentEntity shipment = mapper.toEntity(reqDto);
        shipment.setShipmentStatus(ShipmentStatus.PENDING);
        shipment.setTrackingNumber(generateTrackingNumber());
        shipment.setIsDeleted(false);
        shipmentRepo.save(shipment);

        return new MessageResponse("Shipment Created Successfully");
    }

    @Override
    public List<ShipmentRespDto> getAllShipments() {
        return shipmentRepo.findAll()
                .stream()
                .filter(s -> !Boolean.TRUE.equals(s.getIsDeleted()))
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public ShipmentRespDto getShipmentById(Long id) {
        ShipmentEntity shipment = shipmentRepo.findById(id)
                .filter(s -> !Boolean.TRUE.equals(s.getIsDeleted()))
                .orElseThrow(() -> new RuntimeException("Shipment not found"));

        return mapper.toDto(shipment);
    }

    @Override
    public MessageResponse updateShipment(Long id, ShipmentReqDto reqDto) {
        ShipmentEntity shipment = shipmentRepo.findById(id)
                .filter(s -> !Boolean.TRUE.equals(s.getIsDeleted()))
                .orElseThrow(() -> new RuntimeException("Shipment not found"));

        mapper.updateEntity(shipment, reqDto);
        shipmentRepo.save(shipment);

        return new MessageResponse("Shipment Updated Successfully");
    }

    @Override
    public MessageResponse updateShipmentStatus(Long id, ShipmentStatus status) {
        ShipmentEntity shipment = shipmentRepo.findById(id)
                .filter(s -> !Boolean.TRUE.equals(s.getIsDeleted()))
                .orElseThrow(() -> new RuntimeException("Shipment not found"));

        shipment.setShipmentStatus(status);
        shipmentRepo.save(shipment);

        return new MessageResponse("Shipment Status Updated Successfully");
    }

    @Override
    public MessageResponse deleteShipment(Long id) {
        ShipmentEntity shipment = shipmentRepo.findById(id)
                .filter(s -> !Boolean.TRUE.equals(s.getIsDeleted()))
                .orElseThrow(() -> new RuntimeException("Shipment not found"));

        shipment.setIsDeleted(true);
        shipmentRepo.save(shipment);

        return new MessageResponse("Shipment Deleted Successfully");
    }

    private String generateTrackingNumber() {
        return "TRK" + System.currentTimeMillis();
    }
}

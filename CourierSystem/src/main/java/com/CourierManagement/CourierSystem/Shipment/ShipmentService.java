package com.CourierManagement.CourierSystem.Shipment;

import java.util.List;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface ShipmentService {

	
	    MessageResponse addShipment(ShipmentReqDto reqDto);

	    List<ShipmentRespDto> getAllShipments();
	    ShipmentRespDto getShipmentById(Long id);
	    
	    MessageResponse deleteShipment(Long id);

	    MessageResponse updateShipmentStatus(Long id, ShipmentStatus status);

		MessageResponse updateShipment(Long id, ShipmentReqDto reqDto);
}

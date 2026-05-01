package com.CourierManagement.CourierSystem.Delivery;

import java.util.List;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface DeliveryService {

	MessageResponse addDelivery(DeliveryReqDto reqDto);

    List<DeliveryRespDto> getAllDeliveries();
    DeliveryRespDto getDeliveryById(Long id);
    
    MessageResponse deleteDelivery(Long id);

    MessageResponse updateDeliveryStatus(Long id, DeliveryStatus status);

	MessageResponse updateDelivery(Long id, DeliveryReqDto reqDto);
	
}

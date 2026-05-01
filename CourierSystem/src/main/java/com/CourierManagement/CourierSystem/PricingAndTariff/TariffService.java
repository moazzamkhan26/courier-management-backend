package com.CourierManagement.CourierSystem.PricingAndTariff;

import java.util.List;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface TariffService {

	
	MessageResponse addTariff(TariffReqDto reqDto);

    List<TariffRespDto> getAllTariffs();
    TariffRespDto getTariffById(Long id);
    
    MessageResponse deleteTariff(Long id);

    MessageResponse updateTariffStatus(Long id, TariffStatus status);

	MessageResponse updateTariff(Long id, TariffReqDto reqDto);
}
